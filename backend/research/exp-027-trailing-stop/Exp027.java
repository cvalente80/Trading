import dev.cvalente.trading.domain.Candle;
import dev.cvalente.trading.domain.StrategyType;
import dev.cvalente.trading.research.BacktestComparison;
import dev.cvalente.trading.research.BacktestConfig;
import dev.cvalente.trading.research.ReplayBacktester;
import dev.cvalente.trading.research.WalkForwardStudy;
import java.nio.file.Path;
import java.time.YearMonth;
import java.util.List;

/** Fixed sensitivity study for ATR trailing stops. */
public class Exp027 {
    public static void main(String[] args) throws Exception {
        System.out.println("trailingAtr,month,symbol,partition,candles,trades,fees,returnPct,buyHoldPct,drawdownPct,winsUsdt,lossesUsdt");
        for (YearMonth period : List.of(YearMonth.of(2024, 5), YearMonth.of(2024, 6), YearMonth.of(2024, 7), YearMonth.of(2024, 8))) {
            boolean holdout = period.getMonthValue() == 8;
            for (String symbol : List.of("BTCUSDT", "ETHUSDT", "SOLUSDT")) {
                var month = Exp011.load(Path.of(args[0]), symbol, period);
                for (double trailingAtr : List.of(0.0, 1.0, 1.5)) {
                    var config = new BacktestConfig(.25, .001, .0005, false, false, false, false,
                        true, true, trailingAtr, 0, Double.POSITIVE_INFINITY, 20, 45, 68, 0, 2, 4, 0,
                        32, 55, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, false, 0, 2, 0, false, false, false, false);
                    if (holdout) emit(period, symbol, "final", trailingAtr, month, BacktestComparison.run(month, StrategyType.DAY, 10000, config).combined());
                    else { var w = WalkForwardStudy.split(month, .5, .2); emit(period, symbol, "test", trailingAtr, w.outOfSample(), WalkForwardStudy.evaluate(w, StrategyType.DAY, 10000, config).get(2)); }
                }
            }
        }
    }
    private static void emit(YearMonth m, String s, String p, double trailingAtr, List<Candle> c, ReplayBacktester.Report r) {
        double w=0,l=0; for (var t:r.trades()) if(t.netPnl()>0)w+=t.netPnl();else l-=t.netPnl();
        System.out.printf(java.util.Locale.ROOT,"%.1f,%s,%s,%s,%d,%d,%.8f,%.8f,%.8f,%.8f,%.8f,%.8f%n",trailingAtr,m,s,p,c.size(),r.completedTrades(),r.totalFees(),r.netReturnPercent(),r.buyHoldPercent(),r.maxDrawdownPercent(),w,l);
    }
}
