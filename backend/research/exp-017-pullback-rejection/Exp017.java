import dev.cvalente.trading.domain.Candle;
import dev.cvalente.trading.domain.StrategyType;
import dev.cvalente.trading.research.BacktestComparison;
import dev.cvalente.trading.research.BacktestConfig;
import dev.cvalente.trading.research.ReplayBacktester;
import dev.cvalente.trading.research.WalkForwardStudy;
import java.nio.file.Path;
import java.time.YearMonth;
import java.util.List;

/** Matched EXP-013 and pullback-rejection replays. */
public class Exp017 {
    public static void main(String[] args) throws Exception {
        System.out.println("rejection,month,symbol,partition,candles,trades,fees,returnPct,buyHoldPct,drawdownPct,winsUsdt,lossesUsdt");
        for (YearMonth period : List.of(YearMonth.of(2024, 5), YearMonth.of(2024, 6),
                YearMonth.of(2024, 7), YearMonth.of(2024, 8))) {
            boolean holdout = period.getMonthValue() == 8;
            for (String symbol : List.of("BTCUSDT", "ETHUSDT", "SOLUSDT")) {
                var month = Exp011.load(Path.of(args[0]), symbol, period);
                for (boolean rejection : List.of(false, true)) {
                    var config = new BacktestConfig(.25, .001, .0005, false, false, false, false,
                        true, true, 0, 0, Double.POSITIVE_INFINITY, 20, 45, 68, 1, 2.5, 2, 0,
                        32, 55, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, true, 96, 2, 0, false, rejection);
                    if (holdout) {
                        emit(period, symbol, "final", rejection, month,
                            BacktestComparison.run(month, StrategyType.DAY, 10000, config).combined());
                    } else {
                        var w = WalkForwardStudy.split(month, .5, .2);
                        var reports = WalkForwardStudy.evaluate(w, StrategyType.DAY, 10000, config);
                        emit(period, symbol, "test", rejection, w.outOfSample(), reports.get(2));
                    }
                }
            }
        }
    }

    private static void emit(YearMonth month, String symbol, String phase, boolean rejection,
                             List<Candle> candles, ReplayBacktester.Report report) {
        double wins = 0, losses = 0;
        for (var trade : report.trades()) {
            if (trade.netPnl() > 0) wins += trade.netPnl(); else losses -= trade.netPnl();
        }
        System.out.printf(java.util.Locale.ROOT, "%s,%s,%s,%s,%d,%d,%.8f,%.8f,%.8f,%.8f,%.8f,%.8f%n",
            rejection, month, symbol, phase, candles.size(), report.completedTrades(), report.totalFees(),
            report.netReturnPercent(), report.buyHoldPercent(), report.maxDrawdownPercent(), wins, losses);
    }
}
