package dev.cvalente.trading.execution;

import java.util.Optional;

/** Shared deterministic OHLC fill policy for replay and paper execution. */
public final class ExecutionPolicy {
    private ExecutionPolicy() {}
    public record Exit(String reason, double price) {}

    public static Optional<Exit> existingLong(double open, double low, double high,
                                               double stop, double target, double slippage) {
        validate(open, low, high, stop, target, slippage);
        if (open <= stop) return Optional.of(new Exit("STOP_GAP", open * (1 - slippage)));
        if (low <= stop) return Optional.of(new Exit("STOP", stop * (1 - slippage)));
        if (high >= target) return Optional.of(new Exit("TARGET", target * (1 - slippage)));
        return Optional.empty();
    }

    public static Optional<Exit> entryLong(double open, double low, double stop, double slippage) {
        if (!Double.isFinite(open) || !Double.isFinite(low) || !Double.isFinite(stop) || open <= 0 || low <= 0 || stop <= 0 || low > open)
            throw new IllegalArgumentException("Invalid entry-bar execution prices");
        validateSlippage(slippage);
        if (low > stop) return Optional.empty();
        return Optional.of(new Exit("ENTRY_BAR_STOP", (open <= stop ? open : stop) * (1 - slippage)));
    }

    private static void validate(double open, double low, double high, double stop, double target, double slippage) {
        if (!Double.isFinite(open) || !Double.isFinite(low) || !Double.isFinite(high) || !Double.isFinite(stop) || !Double.isFinite(target) ||
            open <= 0 || low <= 0 || high < low || low > open || high < open || stop <= 0 || target <= 0)
            throw new IllegalArgumentException("Invalid OHLC execution prices");
        validateSlippage(slippage);
    }
    private static void validateSlippage(double value) {
        if (!Double.isFinite(value) || value < 0 || value >= 1) throw new IllegalArgumentException("Invalid execution slippage");
    }
}
