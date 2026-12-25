import dev.cvalente.trading.domain.Candle;
import dev.cvalente.trading.domain.StrategyType;
import dev.cvalente.trading.research.BacktestComparison;
import dev.cvalente.trading.research.BacktestConfig;
import dev.cvalente.trading.research.PerformanceMetrics;
import dev.cvalente.trading.research.ReplayBacktester;
import dev.cvalente.trading.research.WalkForwardStudy;
import java.nio.file.Path;
import java.time.YearMonth;
import java.util.List;

public class Exp035 {
    public static void main(String[] args) throws Exception {
        System.out.println("variant,month,symbol,partition,candles,trades,fees,turnover,returnPct,drawdownPct,expectancy,profitFactor,winsUsdt,lossesUsdt");
        for (YearMonth period : List.of(YearMonth.of(2024,5),YearMonth.of(2024,6),YearMonth.of(2024,7),YearMonth.of(2024,8))) {
            boolean holdout = period.getMonthValue() == 8;
            for (String symbol : List.of("BTCUSDT","ETHUSDT","SOLUSDT")) {
                var month = Exp011.load(Path.of(args[0]), symbol, period);
                for (String variant : List.of("reference","candidate")) {
                    boolean candidate = variant.equals("candidate");
                    var config = new BacktestConfig(.25,.001,.0005,false,false,candidate,false,true,true,0,0,Double.POSITIVE_INFINITY,20,
                        candidate?35:45,candidate?50:68,0,2,4,0,candidate?50:32,candidate?65:55,Double.POSITIVE_INFINITY,Double.POSITIVE_INFINITY,false,0,2,0,false,false,false,false);
                    var report = holdout ? BacktestComparison.run(month,StrategyType.DAY,10000,config).combined() : WalkForwardStudy.evaluate(WalkForwardStudy.split(month,.5,.2),StrategyType.DAY,10000,config).get(2);
                    emit(variant,period,symbol,holdout?"final":"test",month,report);
                }
            }
        }
    }
    private static void emit(String v,YearMonth m,String s,String p,List<Candle> c,ReplayBacktester.Report r) {
        double w=0,l=0; for(var t:r.trades()) if(t.netPnl()>0)w+=t.netPnl(); else l-=t.netPnl();
        var metrics=PerformanceMetrics.trades(r.trades());
        System.out.printf(java.util.Locale.ROOT,"%s,%s,%s,%s,%d,%d,%.8f,%.8f,%.8f,%.8f,%.8f,%.8f,%.8f,%.8f%n",v,m,s,p,c.size(),r.completedTrades(),r.totalFees(),r.totalFees()/0.001,r.netReturnPercent(),r.maxDrawdownPercent(),metrics.expectancy(),metrics.profitFactor(),w,l);
    }
}
