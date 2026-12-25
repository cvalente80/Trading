package dev.cvalente.trading.research;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BacktestConfigTest {
    @Test void conservativeSizingIsHalfPercent() {
        assertEquals(.5, BacktestConfig.conservative(.001, .0005).riskPercent());
    }

    @Test void spacingStartsAfterTheFirstFillAndIncludesTheBoundary() {
        var config = new BacktestConfig(.25, .001, .0005, false, false, false, false,
            true, true, 0, 0, Double.POSITIVE_INFINITY, 20, 45, 68, 1, 2.5, 2,
            0, 32, 55, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, true, 96);
        assertTrue(config.entrySpacingElapsed(-1, 62));
        assertFalse(config.entrySpacingElapsed(62, 157));
        assertTrue(config.entrySpacingElapsed(62, 158));
    }

    @Test void targetMustCoverTheConfiguredMultipleOfBothExecutionCosts() {
        var config = new BacktestConfig(.25, .001, .0005, false, false, false, false,
            true, true, 0, 0, Double.POSITIVE_INFINITY, 20, 45, 68, 1, 2.5, 2,
            0, 32, 55, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, true, 96, 2);
        assertFalse(config.targetCoversCosts(.299, 100));
        assertTrue(config.targetCoversCosts(.3, 100));
        assertFalse(config.targetCoversCosts(.3, 101));
    }

    @Test void extendingTheExitTargetPreservesTheEntryCostThreshold() {
        var config = new BacktestConfig(.25, .001, .0005, false, false, false, false,
            true, true, 0, 0, Double.POSITIVE_INFINITY, 20, 45, 68, 1, 2.5, 2,
            0, 32, 55, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, true, 96, 2, 1);
        assertEquals(3, config.exitTargetAtr());
        assertFalse(config.targetCoversCosts(.25, 100));
        assertTrue(config.targetCoversCosts(.3, 100));
    }

    @Test void invalidEmaDistanceIsRejected() {
        assertThrows(IllegalArgumentException.class, () ->
            new BacktestConfig(.5, .001, .0005, false, false, false, false, false, false, 0, 0, -1, 20, 45, 68));
    }

    @Test void trailingAndTimeExitAreConfigurable() {
        var config = new BacktestConfig(.5, .001, .0005, false, false, false, false,
            false, false, 2, 12, 3, 20, 45, 68);
        assertEquals(2, config.trailingStopAtr());
        assertEquals(12, config.maxHoldingCandles());
    }
}
