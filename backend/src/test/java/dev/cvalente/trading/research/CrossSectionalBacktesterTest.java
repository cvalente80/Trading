package dev.cvalente.trading.research;

import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class CrossSectionalBacktesterTest {
    @Test void ranksStrongestLongAndWeakestShort() {
        var s = CrossSectionalBacktester.select(Map.of("BTCUSDT", .1, "ETHUSDT", .3, "SOLUSDT", -.2));
        assertEquals("ETHUSDT", s.longSymbol()); assertEquals("SOLUSDT", s.shortSymbol());
    }
    @Test void usesDeterministicTieBreaks() {
        var s = CrossSectionalBacktester.select(Map.of("BTCUSDT", .1, "ETHUSDT", .1, "SOLUSDT", .1));
        assertNull(s.longSymbol()); assertNull(s.shortSymbol());
    }
    @Test void rebalancesOnlyOnUtcHourBoundary() {
        assertTrue(CrossSectionalBacktester.isRebalance(7200)); assertFalse(CrossSectionalBacktester.isRebalance(7199));
    }
    @Test void sizesRiskBudgetPerSleeve() {
        var s = CrossSectionalBacktester.size(10_000, .25, 2); assertEquals(25, s.riskBudget()); assertEquals(12.5, s.quantity());
    }
    @Test void stopWinsWhenStopAndTargetBothHit() {
        assertEquals(CrossSectionalBacktester.IntrabarExit.STOP, CrossSectionalBacktester.exit(110, 90, 95, 105, true));
        assertEquals(CrossSectionalBacktester.IntrabarExit.STOP, CrossSectionalBacktester.exit(110, 90, 105, 95, false));
    }
}
