import dev.cvalente.trading.domain.Candle;
import dev.cvalente.trading.domain.StrategyType;
import dev.cvalente.trading.research.BacktestComparison;
import dev.cvalente.trading.research.BacktestConfig;
import dev.cvalente.trading.research.ReplayBacktester;
import dev.cvalente.trading.research.WalkForwardStudy;
import java.nio.file.Path;
import java.time.YearMonth;
import java.util.List;

/** Matched EXP-013 and tighter-stop replays using the same archive reader and metrics. */
public class Exp015 {
    public static void main(String[] args) throws Exception {
        System.out.println("stopAtr,stopHits,targetHits,winningTrades,month,symbol,partition,spacing,firstOpen,endExclusive,candles,trades,fees,returnPct,buyHoldPct,worstSleeveDrawdownPct,winsUsdt,lossesUsdt");
        for (YearMonth period : List.of(YearMonth.of(2024, 9), YearMonth.of(2024, 10),
                YearMonth.of(2024, 11), YearMonth.of(2024, 12))) {
            boolean holdout = period.getMonthValue() == 12;
            for (String symbol : List.of("BTCUSDT", "ETHUSDT", "SOLUSDT")) {
                var month = Exp011.load(Path.of(args[0]), symbol, period);
                for (double stopAtr : List.of(2.5, 1.5)) {
                    var config = new BacktestConfig(.25, .001, .0005, false, false, false, false,
                        true, true, 0, 0, Double.POSITIVE_INFINITY, 20, 45, 68, 1, stopAtr, 2, 0,
                        32, 55, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, true, 96, 2, 0);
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
        int stopHits = 0, targetHits = 0, winningTrades = 0;
        for (var trade : report.trades()) {
            double range = 0;
            for (int i = trade.entryIndex() - 14; i < trade.entryIndex(); i++) {
                double prevClose = candles.get(i - 1).close().doubleValue();
                double high = candles.get(i).high().doubleValue(), low = candles.get(i).low().doubleValue();
                range += Math.max(high, prevClose) - Math.min(low, prevClose);
            }
            double entryAtr = range / 14;
            double close = candles.get(trade.entryIndex() - 1).close().doubleValue();
            double tolerance = 8 * Math.ulp(trade.entry());
            if (2 * entryAtr + tolerance < close * .006)
                throw new IllegalStateException("EXP-013 entry cost threshold violated");
            double expectedTarget = trade.entry() + Math.copySign(entryAtr * config.exitTargetAtr(), trade.quantity());
            if (Math.abs(trade.takeProfit() - expectedTarget) > tolerance)
                throw new IllegalStateException("Unexpected exit target");
            double expectedStop = trade.entry() - Math.copySign(entryAtr * config.stopAtr(), trade.quantity());
            if (Math.abs(trade.stopLoss() - expectedStop) > tolerance)
                throw new IllegalStateException("Unexpected stop");
            if (trade.reason().contains("STOP")) stopHits++;
            if ("TARGET".equals(trade.reason())) targetHits++;
            if (trade.netPnl() > 0) winningTrades++;
        }
        System.out.printf("%s,%d,%d,%d,", config.stopAtr(), stopHits, targetHits, winningTrades);
        Exp011.emit(period, symbol, phase, config.minEntrySpacingCandles(), candles, report);
    }
}
