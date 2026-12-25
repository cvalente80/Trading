import dev.cvalente.trading.domain.Candle;
import dev.cvalente.trading.domain.StrategyType;
import dev.cvalente.trading.research.BacktestComparison;
import dev.cvalente.trading.research.BacktestConfig;
import dev.cvalente.trading.research.ReplayBacktester;
import dev.cvalente.trading.research.WalkForwardStudy;
import java.nio.file.Path;
import java.time.YearMonth;
import java.util.List;

/** Matched EXP-011 and cost-filtered replays using the same archive reader and metrics. */
public class Exp013 {
    public static void main(String[] args) throws Exception {
        System.out.println("minTargetCostMultiple,month,symbol,partition,spacing,firstOpen,endExclusive,candles,trades,fees,returnPct,buyHoldPct,worstSleeveDrawdownPct,winsUsdt,lossesUsdt");
        for (YearMonth period : List.of(YearMonth.of(2025, 5), YearMonth.of(2025, 6),
                YearMonth.of(2025, 7), YearMonth.of(2025, 8))) {
            boolean holdout = period.getMonthValue() == 8;
            for (String symbol : List.of("BTCUSDT", "ETHUSDT", "SOLUSDT")) {
                var month = Exp011.load(Path.of(args[0]), symbol, period);
                for (int multiple : List.of(0, 2)) {
                    var config = new BacktestConfig(.25, .001, .0005, false, false, false, false,
                        true, true, 0, 0, Double.POSITIVE_INFINITY, 20, 45, 68, 1, 2.5, 2, 0,
                        32, 55, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, true, 96, multiple);
                    if (holdout) {
                        var report = BacktestComparison.run(month, StrategyType.DAY, 10000, config).combined();
                        emit(period, symbol, "final", config, month, report);
                    } else {
                        var w = WalkForwardStudy.split(month, .5, .2);
                        var reports = WalkForwardStudy.evaluate(w, StrategyType.DAY, 10000, config);
                        emit(period, symbol, "train", config, w.train(), reports.get(0));
                        emit(period, symbol, "validation", config, w.validation(), reports.get(1));
                        emit(period, symbol, "test", config, w.outOfSample(), reports.get(2));
                    }
                }
            }
        }
    }

    private static void emit(YearMonth period, String symbol, String phase, BacktestConfig config,
                             List<Candle> candles, ReplayBacktester.Report report) {
        if (config.minTargetCostMultiple() > 0) {
            for (var trade : report.trades()) {
                double grossTarget = Math.abs(trade.takeProfit() - trade.entry());
                double close = candles.get(trade.entryIndex() - 1).close().doubleValue();
                if (grossTarget + Math.ulp(trade.entry()) < close * .006)
                    throw new IllegalStateException("Target below the pre-registered 0.60% threshold");
            }
        }
        System.out.print(config.minTargetCostMultiple() + ",");
        Exp011.emit(period, symbol, phase, config.minEntrySpacingCandles(), candles, report);
    }
}
