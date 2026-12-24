package dev.cvalente.trading.paper;

import dev.cvalente.trading.domain.Candle;
import dev.cvalente.trading.execution.ExecutionPolicy;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Small executable contract before attempting broker/scheduler refactors. */
class MinimalBacktestPaperEquivalenceTest {
    @Test void oneStopTradeMatchesEntryFeeExitFeePnlAndEquity() {
        double initial = 10_000;
        double feeRate = .001;
        double slippage = .0005;
        double quantity = 1;
        double entry = 100 * (1 + slippage);
        double stop = 95;
        var paperExit = ExecutionPolicy.existingLong(100, 94, 101, stop, 110, slippage)
            .orElseThrow();

        double entryFee = quantity * entry * feeRate;
        double exitFee = quantity * paperExit.price() * feeRate;
        double expectedEquity = initial - quantity * entry - entryFee
            + quantity * paperExit.price() - exitFee;

        var paper = new IsolatedPaperPortfolio("minimal", initial, feeRate, slippage);
        paper.enterLong(quantity, entry, stop, 110, Instant.EPOCH);
        var snapshot = paper.onCandle(candle(100, 94, 101, 99, 60));

        assertEquals("STOP", paperExit.reason());
        assertEquals(0, snapshot.quantity(), 1e-12);
        assertEquals(expectedEquity, snapshot.equity(), 1e-9);
        assertEquals(entryFee + exitFee, snapshot.fills().get(0).fee() + snapshot.fills().get(1).fee(), 1e-9);
        assertEquals(expectedEquity - initial, snapshot.fills().get(1).pnl(), 1e-9);
    }

    private static Candle candle(double open, double low, double high, double close, long seconds) {
        return new Candle(Instant.ofEpochSecond(seconds), BigDecimal.valueOf(open), BigDecimal.valueOf(high),
            BigDecimal.valueOf(low), BigDecimal.valueOf(close), BigDecimal.ONE, BigDecimal.ONE);
    }
}
