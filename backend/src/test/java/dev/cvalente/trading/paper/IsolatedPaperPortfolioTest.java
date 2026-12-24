package dev.cvalente.trading.paper;

import dev.cvalente.trading.domain.Candle;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.Instant;
import static org.junit.jupiter.api.Assertions.*;

class IsolatedPaperPortfolioTest {
    @Test void portfoliosAreIsolatedAndUseStopFirstPolicy() {
        var chosen = new IsolatedPaperPortfolio("chosen", 10_000, .001, .0005);
        var baseline = new IsolatedPaperPortfolio("baseline", 10_000, .001, .0005);
        chosen.enterLong(1, 100, 95, 110, Instant.EPOCH);
        baseline.enterLong(1, 100, 50, 200, Instant.EPOCH);
        var candle = candle(100, 90, 115, 100, 60);
        var a = chosen.onCandle(candle); var b = baseline.onCandle(candle);
        assertEquals("chosen", a.portfolioId());
        assertEquals("baseline", b.portfolioId());
        assertEquals("STOP", a.fills().get(1).reason());
        assertEquals(0, a.quantity());
        assertEquals(1, b.quantity());
        assertNotEquals(a.equity(), b.equity());
    }

    private static Candle candle(double open, double low, double high, double close, long seconds) {
        return new Candle(Instant.ofEpochSecond(seconds), BigDecimal.valueOf(open), BigDecimal.valueOf(high),
            BigDecimal.valueOf(low), BigDecimal.valueOf(close), BigDecimal.ONE, BigDecimal.ONE);
    }
}
