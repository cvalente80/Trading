package dev.cvalente.trading.research;

import java.util.*;

/** Deterministic cross-sectional controls used by EXP-056. */
public final class CrossSectionalBacktester {
    private CrossSectionalBacktester() {}
    public record Ranked(String symbol, double return20) {}
    public record Selection(String longSymbol, String shortSymbol) {}
    public record PositionSizing(double riskBudget, double riskPerUnit, double quantity) {}
    public enum IntrabarExit { STOP, TARGET, NONE }

    private static final List<String> ORDER = List.of("BTCUSDT", "ETHUSDT", "SOLUSDT");

    public static Selection select(Map<String, Double> returns) {
        if (!returns.keySet().containsAll(ORDER) || returns.size() != ORDER.size()) throw new IllegalArgumentException("universe");
        List<Ranked> r = ORDER.stream().map(s -> new Ranked(s, returns.get(s))).sorted(Comparator.comparingDouble(Ranked::return20).thenComparingInt(x -> ORDER.indexOf(x.symbol()))).toList();
        String low = r.get(0).symbol();
        List<Ranked> desc = ORDER.stream().map(s -> new Ranked(s, returns.get(s))).sorted(Comparator.comparingDouble(Ranked::return20).reversed().thenComparingInt(x -> ORDER.indexOf(x.symbol()))).toList();
        String high = desc.get(0).symbol();
        return high.equals(low) ? new Selection(null, null) : new Selection(high, low);
    }
    public static boolean isRebalance(long epochSecond) { return epochSecond % 3600 == 0; }
    public static PositionSizing size(double equity, double riskPercent, double riskPerUnit) {
        if (equity <= 0 || riskPercent <= 0 || riskPerUnit <= 0) throw new IllegalArgumentException("sizing");
        return new PositionSizing(equity * riskPercent / 100.0, riskPerUnit, equity * riskPercent / 100.0 / riskPerUnit);
    }
    public static IntrabarExit exit(double high, double low, double stop, double target, boolean isLong) {
        boolean stopHit = isLong ? low <= stop : high >= stop;
        boolean targetHit = isLong ? high >= target : low <= target;
        if (stopHit) return IntrabarExit.STOP;
        if (targetHit) return IntrabarExit.TARGET;
        return IntrabarExit.NONE;
    }
}
