package dev.cvalente.trading.api;

import dev.cvalente.trading.domain.StrategyType;
import dev.cvalente.trading.market.CandleHistoryService;
import dev.cvalente.trading.research.BacktestHistoryService;
import dev.cvalente.trading.research.ReplayBacktester;
import dev.cvalente.trading.research.BacktestConfig;
import dev.cvalente.trading.research.BacktestComparison;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/research")
@CrossOrigin(origins = "http://localhost:5174")
public class ResearchController {
    private final CandleHistoryService historyCandles;
    private final BacktestHistoryService history;
    public ResearchController(CandleHistoryService historyCandles, BacktestHistoryService history) {
        this.historyCandles = historyCandles; this.history = history;
    }
    public record SavedBacktest(Long id, ReplayBacktester.Report report,
                                String strategyVersion, String configuration) {}
    public record StudyCell(String symbol, String interval, String period, String configuration,
                            int candles, double netReturnPercent, double buyHoldPercent,
                            double maxDrawdownPercent, double profitFactor, double expectancy,
                            int completedTrades, double winRatePercent, double winningTradePnl,
                            double losingTradePnlAbs, double totalFees, double sharpe) {}

    private static StudyCell studyCell(String symbol, String interval, String period, String label,
                                       BacktestConfig config, ReplayBacktester.Report r) {
        double wins = 0, losses = 0;
        for (var trade : r.trades()) {
            double pnl = trade.netPnl();
            if (pnl > 0) wins += pnl;
            else losses -= pnl;
        }
        if (config.pullbackEntry()) label = "PULLBACK_" + label;
        if (config.volumeFilter() && !config.adxFilter()) label += "_VOLUME";
        if (config.minEntrySpacingCandles() > 0) label += "_SPACING_" + config.minEntrySpacingCandles();
        if (config.minTargetCostMultiple() > 0) label += "_TARGET_COST_" + config.minTargetCostMultiple();
        if (config.extraExitTargetAtr() > 0) label += "_EXIT_TARGET_ATR_" + config.exitTargetAtr();
        if (config.breakEvenAfterOneAtr()) label += "_BREAKEVEN_1_ATR";
        return new StudyCell(symbol, interval, period, label,
            r.candles(), r.netReturnPercent(), r.buyHoldPercent(), r.maxDrawdownPercent(), r.profitFactor(),
            r.expectancy(), r.completedTrades(), r.winRatePercent(), wins, losses, r.totalFees(), sharpe(r.equityCurve()));
    }
    public record WalkForwardResult(String strategy, int requestedCandles, double trainFraction,
                                    double validationFraction, List<StudyCell> cells) {}
    public record MultiStudyCell(int window, StudyCell cell, int losingTrades, int stopLosses,
                                 int targetWins, int signalExits, double totalLosses, double totalFees,
                                 int longLosingTrades, int shortLosingTrades,
                                 int longStopLosses, int shortStopLosses,
                                 List<TradeDiagnostic> losingTradeDiagnostics,
                                 double sharpe, double sortino, double calmar,
                                 double averageExposurePercent, double maximumExposurePercent,
                                 int maxConsecutiveLosses) {}
    public record TradeDiagnostic(int entryIndex, double netPnl, String reason, double adx,
                                  double rsi, double relativeVolume, double emaDistancePercent,
                                  String regime) {}
    public record MultiWalkForwardResult(String strategy, int candlesPerWindow, int windows,
                                         double trainFraction, double validationFraction,
                                         List<MultiStudyCell> cells) {}
    @GetMapping("/backtest")
    public SavedBacktest backtest(@RequestParam(defaultValue="BTCUSDT") String symbol,
        @RequestParam(defaultValue="DAY") StrategyType strategy,
        @RequestParam(defaultValue="500") int candles,
        @RequestParam(defaultValue="0.001") double fee,
        @RequestParam(defaultValue="0.0005") double slippage,
        @RequestParam(defaultValue="0.5") double riskPercent,
        @RequestParam(defaultValue="false") boolean higherTimeframeTrend,
        @RequestParam(defaultValue="false") boolean adxFilter,
        @RequestParam(defaultValue="false") boolean rsiFilter,
        @RequestParam(defaultValue="false") boolean volumeFilter,
        @RequestParam(defaultValue="true") boolean avoidBearishRegime,
        @RequestParam(defaultValue="false") boolean enableShort,
        @RequestParam(defaultValue="0") double trailingStopAtr,
        @RequestParam(defaultValue="0") int maxHoldingCandles,
        @RequestParam(defaultValue="Infinity") double maxEmaDistancePercent,
        @RequestParam(defaultValue="20") double minAdx,
        @RequestParam(defaultValue="45") double minRsi,
        @RequestParam(defaultValue="68") double maxRsi,
        @RequestParam(defaultValue="false") boolean pullbackEntry,
        @RequestParam(defaultValue="false") boolean breakEvenAfterOneAtr,
        @RequestParam(defaultValue="0") double extraExitTargetAtr,
        @RequestParam(defaultValue="0") double minTargetCostMultiple,
        @RequestParam(defaultValue="0") int minEntrySpacingCandles) {
        String interval = strategy == StrategyType.DAY ? "15m" : "4h";
        var candleHistory = historyCandles.load(symbol, interval, candles);
        if (!candleHistory.complete()) throw new IllegalArgumentException("Cannot backtest incomplete candle history");
        var config = new BacktestConfig(riskPercent, fee, slippage, higherTimeframeTrend,
            adxFilter, rsiFilter, volumeFilter, avoidBearishRegime, enableShort, trailingStopAtr, maxHoldingCandles,
            maxEmaDistancePercent, minAdx, minRsi, maxRsi, 0, 2, 4, 0, 32, 55,
            Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, pullbackEntry, minEntrySpacingCandles, minTargetCostMultiple, extraExitTargetAtr, breakEvenAfterOneAtr);
        var report = enableShort ? dev.cvalente.trading.research.ShortReplayBacktester.run(candleHistory.candles(), strategy, 10000, config)
            : ReplayBacktester.run(candleHistory.candles(), strategy, 10000, config);
        Long id = history.save(symbol, interval, fee, slippage, report, config);
        return new SavedBacktest(id, report, BacktestHistoryService.version(report.strategy(), interval, config), config.canonicalForm());
    }
    @GetMapping("/backtest/compare")
    public BacktestComparison.Result compare(@RequestParam(defaultValue="BTCUSDT") String symbol,
        @RequestParam(defaultValue="DAY") StrategyType strategy,
        @RequestParam(defaultValue="500") int candles,
        @RequestParam(defaultValue="0.001") double fee,
        @RequestParam(defaultValue="0.0005") double slippage,
        @RequestParam(defaultValue="0.5") double riskPercent) {
        String interval = strategy == StrategyType.DAY ? "15m" : "4h";
        var candleHistory = historyCandles.load(symbol, interval, candles);
        if (!candleHistory.complete()) throw new IllegalArgumentException("Cannot backtest incomplete candle history");
        return BacktestComparison.run(candleHistory.candles(), strategy, 10000,
            BacktestConfig.defaults(riskPercent, fee, slippage));
    }

    @GetMapping("/walk-forward")
    public WalkForwardResult walkForward(
        @RequestParam(defaultValue="BTCUSDT,ETHUSDT,SOLUSDT") String symbols,
        @RequestParam(defaultValue="DAY") StrategyType strategy,
        @RequestParam(defaultValue="1000") int candles,
        @RequestParam(defaultValue="0.6") double trainFraction,
        @RequestParam(defaultValue="0.2") double validationFraction,
        @RequestParam(defaultValue="0.001") double fee,
        @RequestParam(defaultValue="0.0005") double slippage,
        @RequestParam(defaultValue="0.5") double riskPercent,
        @RequestParam(defaultValue="false") boolean conservative,
        @RequestParam(defaultValue="true") boolean avoidBearishRegime,
        @RequestParam(defaultValue="false") boolean enableShort,
        @RequestParam(defaultValue="1") int entryConfirmationCandles,
        @RequestParam(defaultValue="2.5") double stopAtr,
        @RequestParam(defaultValue="2") double targetAtr,
        @RequestParam(defaultValue="false") boolean pullbackEntry,
        @RequestParam(defaultValue="false") boolean breakEvenAfterOneAtr,
        @RequestParam(defaultValue="0") double extraExitTargetAtr,
        @RequestParam(defaultValue="0") double minTargetCostMultiple,
        @RequestParam(defaultValue="0") int minEntrySpacingCandles,
        @RequestParam(defaultValue="false") boolean volumeFilter,
        @RequestParam(required=false) Instant endExclusive) {
        if (symbols == null || symbols.isBlank() || symbols.split(",").length > 8)
            throw new IllegalArgumentException("Use between 1 and 8 symbols");
        String interval = strategy == StrategyType.DAY ? "15m" : "4h";
        BacktestConfig config = new BacktestConfig(riskPercent, fee, slippage,
            conservative, conservative, conservative, conservative || volumeFilter,
            conservative || avoidBearishRegime, enableShort,
            conservative ? 2 : 0, conservative ? 96 : 0,
            conservative ? 3 : Double.POSITIVE_INFINITY, conservative ? 30 : 20, conservative ? 50 : 45, conservative ? 62 : 68,
            conservative ? 0 : 0, conservative ? 2.5 : 2, conservative ? 2.5 : 4,
            conservative ? 20 : 0, conservative ? 38 : 32, conservative ? 50 : 55,
            conservative ? 3 : Double.POSITIVE_INFINITY, conservative ? 2 : Double.POSITIVE_INFINITY);
        config = withAtrExitConfig(config, entryConfirmationCandles, stopAtr, targetAtr, pullbackEntry, minEntrySpacingCandles, minTargetCostMultiple, extraExitTargetAtr, breakEvenAfterOneAtr);
        List<StudyCell> cells = new ArrayList<>();
        for (String raw : symbols.split(",")) {
            String symbol = raw.trim().toUpperCase();
            if (symbol.isBlank()) continue;
            var history = historyCandles.load(symbol, interval, candles, endExclusive);
            if (!history.complete()) throw new IllegalArgumentException("Incomplete candle history for " + symbol);
            var window = dev.cvalente.trading.research.WalkForwardStudy.split(history.candles(), trainFraction, validationFraction);
            var reports = dev.cvalente.trading.research.WalkForwardStudy.evaluate(window, strategy, 10000, config);
            String[] periods = {"TRAIN", "VALIDATION", "OUT_OF_SAMPLE"};
            for (int i = 0; i < reports.size(); i++) {
                var r = reports.get(i);
                String label = conservative && enableShort ? "ROBUST_LONG_SHORT_50_50"
                    : (conservative ? "CONSERVATIVE" : (enableShort ? "RELAXED_LONG_SHORT_50_50" : "BASELINE"));
                cells.add(studyCell(symbol, interval, periods[i], label, config, r));
            }
        }
        return new WalkForwardResult(strategy.name(), candles, trainFraction, validationFraction, List.copyOf(cells));
    }

    @GetMapping("/walk-forward/multi-window")
    public MultiWalkForwardResult multiWindowWalkForward(
        @RequestParam(defaultValue="BTCUSDT,ETHUSDT,SOLUSDT") String symbols,
        @RequestParam(defaultValue="DAY") StrategyType strategy,
        @RequestParam(defaultValue="2000") int candlesPerWindow,
        @RequestParam(defaultValue="3") int windows,
        @RequestParam(defaultValue="0.5") double trainFraction,
        @RequestParam(defaultValue="0.2") double validationFraction,
        @RequestParam(defaultValue="0.001") double fee,
        @RequestParam(defaultValue="0.0005") double slippage,
        @RequestParam(defaultValue="0.5") double riskPercent,
        @RequestParam(defaultValue="false") boolean conservative,
        @RequestParam(defaultValue="true") boolean avoidBearishRegime,
        @RequestParam(defaultValue="false") boolean enableShort,
        @RequestParam(defaultValue="1") int entryConfirmationCandles,
        @RequestParam(defaultValue="2.5") double stopAtr,
        @RequestParam(defaultValue="2") double targetAtr,
        @RequestParam(defaultValue="false") boolean pullbackEntry,
        @RequestParam(defaultValue="false") boolean breakEvenAfterOneAtr,
        @RequestParam(defaultValue="0") double extraExitTargetAtr,
        @RequestParam(defaultValue="0") double minTargetCostMultiple,
        @RequestParam(defaultValue="0") int minEntrySpacingCandles,
        @RequestParam(defaultValue="false") boolean volumeFilter,
        @RequestParam(required=false) Instant endExclusive) {
        if (symbols == null || symbols.isBlank() || symbols.split(",").length > 8)
            throw new IllegalArgumentException("Use between 1 and 8 symbols");
        if (windows < 2 || windows > 5 || candlesPerWindow < 210 || candlesPerWindow * windows > 10000)
            throw new IllegalArgumentException("Use 2-5 windows and a total of at most 10000 candles");
        String interval = strategy == StrategyType.DAY ? "15m" : "4h";
        BacktestConfig config = new BacktestConfig(riskPercent, fee, slippage,
            conservative, conservative, conservative, conservative || volumeFilter,
            conservative || avoidBearishRegime, enableShort,
            conservative ? 2 : 0, conservative ? 96 : 0,
            conservative ? 3 : Double.POSITIVE_INFINITY, conservative ? 30 : 20, conservative ? 50 : 45, conservative ? 62 : 68,
            conservative ? 0 : 0, conservative ? 2.5 : 2, conservative ? 2.5 : 4,
            conservative ? 20 : 0, conservative ? 38 : 32, conservative ? 50 : 55,
            conservative ? 3 : Double.POSITIVE_INFINITY, conservative ? 2 : Double.POSITIVE_INFINITY);
        config = withAtrExitConfig(config, entryConfirmationCandles, stopAtr, targetAtr, pullbackEntry, minEntrySpacingCandles, minTargetCostMultiple, extraExitTargetAtr, breakEvenAfterOneAtr);
        List<MultiStudyCell> cells = new ArrayList<>();
        String[] periods = {"TRAIN", "VALIDATION", "OUT_OF_SAMPLE"};
        for (String raw : symbols.split(",")) {
            String symbol = raw.trim().toUpperCase();
            if (symbol.isBlank()) continue;
            var history = historyCandles.load(symbol, interval, candlesPerWindow * windows, endExclusive);
            if (!history.complete()) throw new IllegalArgumentException("Incomplete candle history for " + symbol);
            for (int window = 0; window < windows; window++) {
                int from = window * candlesPerWindow;
                var slice = history.candles().subList(from, from + candlesPerWindow);
                var split = dev.cvalente.trading.research.WalkForwardStudy.split(slice, trainFraction, validationFraction);
                var reports = dev.cvalente.trading.research.WalkForwardStudy.evaluate(split, strategy, 10000, config);
                for (int i = 0; i < reports.size(); i++) {
                    var r = reports.get(i);
                    String label = conservative && enableShort ? "ROBUST_LONG_SHORT_50_50"
                        : (conservative ? "CONSERVATIVE" : (enableShort ? "RELAXED_LONG_SHORT_50_50" : "BASELINE"));
                    var studyCell = studyCell(symbol, interval, periods[i], label, config, r);
                    if ("OUT_OF_SAMPLE".equals(periods[i])) {
                        var trades = r.trades();
                        int losingTrades = (int) trades.stream().filter(t -> t.netPnl() < 0).count();
                        int stopLosses = (int) trades.stream().filter(t -> t.reason().contains("STOP")).count();
                        int targetWins = (int) trades.stream().filter(t -> "TARGET".equals(t.reason())).count();
                        int signalExits = (int) trades.stream().filter(t -> t.reason().contains("CROSS") || t.reason().contains("TIME")).count();
                        double totalLosses = trades.stream().filter(t -> t.netPnl() < 0).mapToDouble(t -> t.netPnl()).sum();
                        int longLosingTrades = (int) trades.stream().filter(t -> t.quantity() > 0 && t.netPnl() < 0).count();
                        int shortLosingTrades = (int) trades.stream().filter(t -> t.quantity() < 0 && t.netPnl() < 0).count();
                        int longStopLosses = (int) trades.stream().filter(t -> t.quantity() > 0 && t.reason().contains("STOP")).count();
                        int shortStopLosses = (int) trades.stream().filter(t -> t.quantity() < 0 && t.reason().contains("STOP")).count();
                        List<TradeDiagnostic> diagnostics = trades.stream().filter(t -> t.netPnl() < 0)
                            .map(t -> new TradeDiagnostic(t.entryIndex(), t.netPnl(), t.reason(), t.entryAdx(),
                                t.entryRsi(), t.entryRelativeVolume(), t.entryEmaDistancePercent(), t.entryRegime()))
                            .toList();
                        cells.add(new MultiStudyCell(window + 1, studyCell, losingTrades, stopLosses,
                            targetWins, signalExits, totalLosses, r.totalFees(), longLosingTrades,
                            shortLosingTrades, longStopLosses, shortStopLosses, diagnostics,
                            studyCell.sharpe(), sortino(r.equityCurve()), calmar(r.netReturnPercent(), r.maxDrawdownPercent()),
                            averageExposurePercent(r.exposureCurve(), r.initialEquity()), maximumExposurePercent(r.exposureCurve(), r.initialEquity()),
                            dev.cvalente.trading.research.PerformanceMetrics.trades(trades).maxConsecutiveLosses()));
                    } else {
                        cells.add(new MultiStudyCell(window + 1, studyCell, 0, 0, 0, 0, 0, r.totalFees(), 0, 0, 0, 0, List.of(),
                            0, 0, calmar(r.netReturnPercent(), r.maxDrawdownPercent()), 0, 0, 0));
                    }
                }
            }
        }
        return new MultiWalkForwardResult(strategy.name(), candlesPerWindow, windows,
            trainFraction, validationFraction, List.copyOf(cells));
    }

    private static BacktestConfig withAtrExitConfig(BacktestConfig base, int entryConfirmationCandles,
                                                     double stopAtr, double targetAtr, boolean pullbackEntry, int minEntrySpacingCandles,
                                                     double minTargetCostMultiple, double extraExitTargetAtr, boolean breakEvenAfterOneAtr) {
        return new BacktestConfig(base.riskPercent(), base.fee(), base.slippage(),
            base.higherTimeframeTrend(), base.adxFilter(), base.rsiFilter(), base.volumeFilter(),
            base.avoidBearishRegime(), base.enableShort(), base.trailingStopAtr(), base.maxHoldingCandles(),
            base.maxEmaDistancePercent(), base.minAdx(), base.minRsi(), base.maxRsi(),
            entryConfirmationCandles, stopAtr, targetAtr, base.cooldownAfterStopCandles(),
            base.shortMinRsi(), base.shortMaxRsi(), base.maxRelativeVolume(), base.maxEntryRangeAtr(), pullbackEntry, minEntrySpacingCandles, minTargetCostMultiple, extraExitTargetAtr, breakEvenAfterOneAtr);
    }

    private static double[] candleReturns(List<Double> equity) {
        if (equity == null || equity.size() < 2) return new double[0];
        double[] result = new double[equity.size() - 1];
        for (int i = 1; i < equity.size(); i++) {
            double previous = equity.get(i - 1), current = equity.get(i);
            result[i - 1] = previous > 0 ? current / previous - 1 : 0;
        }
        return result;
    }

    private static double sharpe(List<Double> equity) {
        double[] values = candleReturns(equity);
        if (values.length < 2) return 0;
        double mean = java.util.Arrays.stream(values).average().orElse(0);
        double variance = java.util.Arrays.stream(values).map(v -> (v - mean) * (v - mean)).sum() / (values.length - 1);
        return variance == 0 ? 0 : mean / Math.sqrt(variance) * Math.sqrt(values.length);
    }

    private static double sortino(List<Double> equity) {
        double[] values = candleReturns(equity);
        if (values.length == 0) return 0;
        double mean = java.util.Arrays.stream(values).average().orElse(0);
        double downside = java.util.Arrays.stream(values).filter(v -> v < 0).map(v -> v * v).average().orElse(0);
        return downside == 0 ? (mean > 0 ? Double.POSITIVE_INFINITY : 0) : mean / Math.sqrt(downside) * Math.sqrt(values.length);
    }

    private static double calmar(double returnPercent, double drawdownPercent) {
        return drawdownPercent == 0 ? 0 : returnPercent / drawdownPercent;
    }

    private static double averageExposurePercent(List<Double> notional, double initial) {
        if (notional == null || notional.isEmpty() || initial <= 0) return 0;
        return 100 * notional.stream().mapToDouble(Math::abs).average().orElse(0) / initial;
    }

    private static double maximumExposurePercent(List<Double> notional, double initial) {
        if (notional == null || notional.isEmpty() || initial <= 0) return 0;
        return 100 * notional.stream().mapToDouble(v -> Math.abs(v) / initial).max().orElse(0);
    }
    @GetMapping("/candles")
    public CandleHistoryService.History candles(@RequestParam(defaultValue="BTCUSDT") String symbol,
        @RequestParam(defaultValue="15m") String interval,
        @RequestParam(defaultValue="500") int limit, @RequestParam(required=false) Instant endExclusive) {
        return historyCandles.load(symbol, interval, limit, endExclusive);
    }
    @GetMapping("/backtests")
    public List<BacktestHistoryService.RunSummary> recent() { return history.recent(); }
    @GetMapping("/backtests/{id}")
    public BacktestHistoryService.RunDetails detail(@PathVariable Long id) { return history.detail(id); }

    @GetMapping(value = "/backtests/{id}/trades.csv", produces = "text/csv")
    public String tradesCsv(@PathVariable Long id) {
        var details = history.detail(id);
        StringBuilder csv = new StringBuilder("entryIndex,exitIndex,entryTime,exitTime,entry,stopLoss,takeProfit,exit,quantity,entryFee,exitFee,netPnl,reason,durationSeconds,entryAdx,entryRsi,entryRelativeVolume,entryEmaDistancePercent,entryRegime\n");
        for (var trade : details.trades()) {
            csv.append(trade.entryIndex()).append(',').append(trade.exitIndex()).append(',')
                .append(value(trade.entryTime())).append(',').append(value(trade.exitTime())).append(',')
                .append(trade.entry()).append(',').append(trade.stopLoss()).append(',').append(trade.takeProfit()).append(',')
                .append(trade.exit()).append(',').append(trade.quantity()).append(',').append(trade.entryFee()).append(',')
                .append(trade.exitFee()).append(',').append(trade.netPnl()).append(',')
                .append(csvValue(trade.reason())).append(',').append(trade.durationSeconds()).append(',')
                .append(trade.entryAdx()).append(',').append(trade.entryRsi()).append(',')
                .append(trade.entryRelativeVolume()).append(',').append(trade.entryEmaDistancePercent()).append(',')
                .append(csvValue(trade.entryRegime())).append('\n');
        }
        return csv.toString();
    }

    private static String value(Object value) { return value == null ? "" : value.toString(); }
    private static String csvValue(String value) {
        if (value == null) return "";
        return value.contains(",") || value.contains("\"") || value.contains("\n")
            ? "\"" + value.replace("\"", "\"\"") + "\"" : value;
    }
}
