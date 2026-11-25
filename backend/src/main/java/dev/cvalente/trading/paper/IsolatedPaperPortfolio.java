package dev.cvalente.trading.paper;

import dev.cvalente.trading.domain.Candle;
import dev.cvalente.trading.execution.ExecutionPolicy;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/** Deterministic isolated PAPER portfolio using the same OHLC exit policy as replay. */
public final class IsolatedPaperPortfolio {
    public record Fill(String reason, Instant time, double price, double quantity, double fee, double pnl) {}
    public record Snapshot(String portfolioId, double cash, double equity, double quantity, double entry,
                           List<Fill> fills) {}

    private final String portfolioId;
    private final double initialCash;
    private final double feeRate;
    private final double slippage;
    private double cash;
    private double quantity;
    private double entry;
    private double stop;
    private double target;
    private final List<Fill> fills = new ArrayList<>();

    public IsolatedPaperPortfolio(String portfolioId, double initialCash, double feeRate, double slippage) {
        if (portfolioId == null || portfolioId.isBlank() || !Double.isFinite(initialCash) || initialCash <= 0 ||
            !Double.isFinite(feeRate) || feeRate < 0 || !Double.isFinite(slippage) || slippage < 0)
            throw new IllegalArgumentException("Invalid isolated paper portfolio");
        this.portfolioId = portfolioId; this.initialCash = initialCash; this.cash = initialCash;
        this.feeRate = feeRate; this.slippage = slippage;
    }

    public synchronized void enterLong(double quantity, double entry, double stop, double target, Instant time) {
        if (this.quantity != 0 || quantity <= 0 || entry <= 0 || stop <= 0 || target <= 0 || time == null)
            throw new IllegalArgumentException("Invalid paper entry");
        double cost = quantity * entry, fee = cost * feeRate;
        if (cash < cost + fee) throw new IllegalArgumentException("Insufficient paper cash");
        this.quantity = quantity; this.entry = entry; this.stop = stop; this.target = target;
        cash -= cost + fee;
        fills.add(new Fill("ENTRY", time, entry, quantity, fee, 0));
    }

    public synchronized Snapshot onCandle(Candle candle) {
        if (candle == null) throw new IllegalArgumentException("Candle is required");
        if (quantity > 0) {
            var decision = ExecutionPolicy.existingLong(candle.open().doubleValue(), candle.low().doubleValue(),
                candle.high().doubleValue(), stop, target, slippage);
            if (decision.isPresent()) close(decision.get().reason(), decision.get().price(), candle.openTime());
        }
        double equity = cash + quantity * candle.close().doubleValue();
        return new Snapshot(portfolioId, cash, equity, quantity, entry, List.copyOf(fills));
    }

    private void close(String reason, double price, Instant time) {
        double gross = quantity * price, fee = gross * feeRate;
        double pnl = gross - fee - quantity * entry * (1 + feeRate);
        cash += gross - fee;
        fills.add(new Fill(reason, time, price, quantity, fee, pnl));
        quantity = 0; entry = 0; stop = 0; target = 0;
    }
}
