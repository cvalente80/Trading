import dev.cvalente.trading.domain.Candle;
import dev.cvalente.trading.domain.StrategyType;
import dev.cvalente.trading.market.CandleSeriesValidator;
import dev.cvalente.trading.research.BacktestComparison;
import dev.cvalente.trading.research.BacktestConfig;
import dev.cvalente.trading.research.ReplayBacktester;
import dev.cvalente.trading.research.WalkForwardStudy;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.time.Instant;
import java.time.YearMonth;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipFile;

/** Replays verified Binance monthly spot archives through the backend research engine. */
public class Exp011 {
    public static void main(String[] args) throws Exception {
        Path directory = Path.of(args[0]);
        System.out.println("month,symbol,partition,spacing,firstOpen,endExclusive,candles,trades,fees,returnPct,buyHoldPct,worstSleeveDrawdownPct,winsUsdt,lossesUsdt");
        for (int month = 9; month <= 12; month++) {
            YearMonth period = YearMonth.of(2025, month);
            for (String symbol : List.of("BTCUSDT", "ETHUSDT", "SOLUSDT")) {
                var candles = load(directory, symbol, period);
                for (int spacing : List.of(0, 96)) {
                    var config = new BacktestConfig(.25, .001, .0005, false, false, false, false,
                        true, true, 0, 0, Double.POSITIVE_INFINITY, 20, 45, 68, 1, 2.5, 2, 0,
                        32, 55, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, true, spacing);
                    if (month == 12) {
                        var report = BacktestComparison.run(candles, StrategyType.DAY, 10000, config).combined();
                        emit(period, symbol, "final", spacing, candles, report);
                    } else {
                        var window = WalkForwardStudy.split(candles, .5, .2);
                        var reports = WalkForwardStudy.evaluate(window, StrategyType.DAY, 10000, config);
                        emit(period, symbol, "train", spacing, window.train(), reports.get(0));
                        emit(period, symbol, "validation", spacing, window.validation(), reports.get(1));
                        emit(period, symbol, "test", spacing, window.outOfSample(), reports.get(2));
                    }
                }
            }
        }
    }

    static List<Candle> load(Path directory, String symbol, YearMonth period) throws Exception {
        String base = symbol + "-15m-" + period;
        Path archive = directory.resolve(base + ".zip");
        String expected = Files.readString(directory.resolve(base + ".zip.CHECKSUM")).trim().split("\\s+")[0];
        String actual = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(archive)));
        if (!actual.equalsIgnoreCase(expected)) throw new IllegalStateException("Checksum mismatch: " + base);
        // Binance spot archives switched from milliseconds to microseconds in January 2025.
        long timestampDivisor = period.isBefore(YearMonth.of(2025, 1)) ? 1 : 1000;
        List<Candle> candles = new ArrayList<>();
        try (ZipFile zip = new ZipFile(archive.toFile());
             var reader = new BufferedReader(new InputStreamReader(zip.getInputStream(zip.getEntry(base + ".csv"))))) {
            for (String line; (line = reader.readLine()) != null;) {
                String[] c = line.split(",");
                Instant open = Instant.ofEpochMilli(Long.parseLong(c[0]) / timestampDivisor);
                candles.add(new Candle(open, new BigDecimal(c[1]), new BigDecimal(c[2]), new BigDecimal(c[3]),
                    new BigDecimal(c[4]), new BigDecimal(c[5]), new BigDecimal(c[7])));
            }
        }
        var start = period.atDay(1).atStartOfDay().toInstant(ZoneOffset.UTC);
        if (!CandleSeriesValidator.isComplete(candles, start, 900000, period.lengthOfMonth() * 96))
            throw new IllegalStateException("Incomplete month: " + base);
        return candles;
    }

    static void emit(YearMonth period, String symbol, String partition, int spacing,
                             List<Candle> candles, ReplayBacktester.Report report) {
        double wins = 0, losses = 0;
        int previousLong = -1, previousShort = -1;
        for (var trade : report.trades()) {
            boolean isLong = trade.quantity() > 0;
            int previous = isLong ? previousLong : previousShort;
            if (previous >= 0 && trade.entryIndex() - previous < spacing)
                throw new IllegalStateException("Entry spacing violated");
            if (isLong) previousLong = trade.entryIndex();
            else previousShort = trade.entryIndex();
            wins += Math.max(0, trade.netPnl());
            losses += Math.max(0, -trade.netPnl());
        }
        System.out.printf(Locale.ROOT, "%s,%s,%s,%d,%s,%s,%d,%d,%.8f,%.8f,%.8f,%.8f,%.8f,%.8f%n",
            period, symbol, partition, spacing, candles.getFirst().openTime(), candles.getLast().openTime().plusSeconds(900),
            candles.size(), report.completedTrades(), report.totalFees(), report.netReturnPercent(),
            report.buyHoldPercent(), report.maxDrawdownPercent(), wins, losses);
    }
}
