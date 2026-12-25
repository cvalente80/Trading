import dev.cvalente.trading.domain.Candle;
import dev.cvalente.trading.domain.StrategyType;
import dev.cvalente.trading.research.BacktestComparison;
import dev.cvalente.trading.research.BacktestConfig;
import dev.cvalente.trading.research.ReplayBacktester;
import dev.cvalente.trading.research.WalkForwardStudy;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.YearMonth;
import java.util.List;

/** Matched EXP-011 and volume-confirmed replays using the same archive reader and metrics. */
public class Exp012 {
    public static void main(String[] args) throws Exception {
        System.out.println("volumeFilter,month,symbol,partition,spacing,firstOpen,endExclusive,candles,trades,fees,returnPct,buyHoldPct,worstSleeveDrawdownPct,winsUsdt,lossesUsdt");
        for (YearMonth period : List.of(YearMonth.of(2025, 9), YearMonth.of(2025, 10),
                YearMonth.of(2025, 11), YearMonth.of(2026, 1))) {
            boolean holdout = period.getYear() == 2026;
            for (String symbol : List.of("BTCUSDT", "ETHUSDT", "SOLUSDT")) {
                var month = Exp011.load(Path.of(args[holdout ? 1 : 0]), symbol, period);
                for (boolean filter : List.of(false, true)) {
                    var config = new BacktestConfig(.25, .001, .0005, false, false, false, filter,
                        true, true, 0, 0, Double.POSITIVE_INFINITY, 20, 45, 68, 1, 2.5, 2, 0,
                        32, 55, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, true, 96);
                    if (holdout) {
                        var candles = month.subList(0, 26 * 96);
                        var report = BacktestComparison.run(candles, StrategyType.DAY, 10000, config).combined();
                        emit(period, symbol, "final", config, candles, report);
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
        if (config.volumeFilter()) {
            for (var trade : report.trades()) {
                int entry = trade.entryIndex();
                var sum = candles.subList(entry - 20, entry).stream()
                    .map(Candle::quoteVolume).reduce(BigDecimal.ZERO, BigDecimal::add);
                if (candles.get(entry - 1).quoteVolume().multiply(BigDecimal.valueOf(20)).compareTo(sum) <= 0)
                    throw new IllegalStateException("Volume condition failed before fill");
            }
        }
        System.out.print(config.volumeFilter() + ",");
        Exp011.emit(period, symbol, phase, config.minEntrySpacingCandles(), candles, report);
    }
}
