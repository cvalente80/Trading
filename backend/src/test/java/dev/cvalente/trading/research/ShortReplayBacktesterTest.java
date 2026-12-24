package dev.cvalente.trading.research;

import dev.cvalente.trading.domain.Candle;
import dev.cvalente.trading.domain.StrategyType;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ShortReplayBacktesterTest {
    @Test void shortReportUsesShortStrategyAndSharedBenchmarks() {
        var report = ShortReplayBacktester.run(flatCandles(100), StrategyType.DAY, 10_000,
            new BacktestConfig(.5, .001, .0005, false, false, false, false, false, true, 0, 0, Double.POSITIVE_INFINITY, 20, 45, 68));
        assertEquals("DAY_SHORT", report.strategy());
        assertEquals(100, report.candles());
        assertTrue(Double.isFinite(report.randomBenchmarkPercent()));
        assertEquals(0, report.completedTrades());
    }

    @Test void profitableShortCreditsOnlyThePriceDifferenceAfterFees() {
        var report = ShortReplayBacktester.run(fallingAfterBearishCross(), StrategyType.DAY, 10_000, config());

        assertTrue(report.completedTrades() > 0);
        assertTrue(report.finalEquity() > report.initialEquity());
        assertTrue(report.trades().stream().anyMatch(t -> t.quantity() < 0 && t.netPnl() > 0));
        assertEquals(report.initialEquity() * report.netReturnPercent() / 100,
            report.finalEquity() - report.initialEquity(), 1e-8);
    }

    @Test void losingShortDoesNotDoubleCountTheEntryNotional() {
        var report = ShortReplayBacktester.run(risingAfterBearishCross(), StrategyType.DAY, 10_000, config());

        assertTrue(report.completedTrades() > 0);
        assertTrue(report.finalEquity() < report.initialEquity(),
            () -> "equity=" + report.finalEquity() + ", trades=" + report.trades());
        assertTrue(report.trades().stream().anyMatch(t -> t.quantity() < 0 && t.netPnl() < 0));
        assertTrue(report.finalEquity() < 20_000,
            "A short loss must not create artificial equity by adding the entry notional twice");
    }

    private static BacktestConfig config() {
        return new BacktestConfig(.5, .001, .0005, false, false, false, false,
            false, true, 0, 0, Double.POSITIVE_INFINITY, 20, 45, 68);
    }

    private static List<Candle> fallingAfterBearishCross() {
        List<Candle> result = baseSeries();
        for (int i = 0; i < 38; i++) result.add(candle(100 - i * 1.5, result.size()));
        for (int i = 0; i < 40; i++) result.add(candle(43 - i * .4, result.size()));
        return result;
    }

    private static List<Candle> risingAfterBearishCross() {
        List<Candle> result = baseSeries();
        for (int i = 0; i < 6; i++) result.add(candle(100 - i * .5, result.size()));
        for (int i = 0; i < 72; i++) result.add(candle(97.5 + i * .8, result.size()));
        return result;
    }

    private static List<Candle> baseSeries() {
        List<Candle> result = new ArrayList<>();
        for (int i = 0; i < 62; i++) result.add(candle(100, i));
        return result;
    }

    private static Candle candle(double close, int index) {
        BigDecimal p = BigDecimal.valueOf(close);
        return new Candle(Instant.ofEpochSecond(index * 900L), p, p.add(BigDecimal.ONE),
            p.subtract(BigDecimal.ONE), p, BigDecimal.TEN, p.multiply(BigDecimal.TEN));
    }

    private static List<Candle> flatCandles(int count) {
        List<Candle> result = new ArrayList<>();
        for (int i = 0; i < count; i++) { BigDecimal p = BigDecimal.valueOf(100);
            result.add(new Candle(Instant.ofEpochSecond(i * 900L), p, p.add(BigDecimal.ONE), p.subtract(BigDecimal.ONE), p, BigDecimal.TEN, p.multiply(BigDecimal.TEN))); }
        return result;
    }
}
