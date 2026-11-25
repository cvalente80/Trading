package dev.cvalente.trading.research;

import java.util.Optional;

/** Deterministic long-only OHLC exit policy used by the replay backtester. */
public final class ExecutionModel {
    private ExecutionModel() {}

    public record Exit(String reason, double price) {}

    /**
     * Evaluates an already open position. A stop is always checked before a target
     * because OHLC data does not reveal the intrabar path.
     */
    public static Optional<Exit> existingPosition(double open, double low, double high,
                                                   double stop, double target, double slippage) {
        return dev.cvalente.trading.execution.ExecutionPolicy.existingLong(open, low, high, stop, target, slippage).map(e -> new Exit(e.reason(), e.price()));
    }

    /** Evaluates a stop on the candle where the position was entered. */
    public static Optional<Exit> entryBar(double open, double low, double stop,
                                          double slippage) {
        return dev.cvalente.trading.execution.ExecutionPolicy.entryLong(open, low, stop, slippage).map(e -> new Exit(e.reason(), e.price()));
    }

    private static void validatePrices(double open, double low, double high,
                                       double stop, double target) {
        if (!Double.isFinite(open) || !Double.isFinite(low) || !Double.isFinite(high) ||
            !Double.isFinite(stop) || !Double.isFinite(target) || open <= 0 || low <= 0 ||
            high < low || low > open || high < open || stop <= 0 || target <= 0) {
            throw new IllegalArgumentException("Invalid OHLC execution prices");
        }
    }

    private static void validateSlippage(double slippage) {
        if (!Double.isFinite(slippage) || slippage < 0 || slippage >= 1) {
            throw new IllegalArgumentException("Invalid execution slippage");
        }
    }
}
