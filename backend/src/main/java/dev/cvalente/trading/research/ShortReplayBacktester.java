package dev.cvalente.trading.research;

import dev.cvalente.trading.domain.Candle;
import dev.cvalente.trading.domain.StrategyType;
import dev.cvalente.trading.strategy.CrossoverSignalPolicy;
import dev.cvalente.trading.strategy.Indicators;

import java.util.ArrayList;
import java.util.List;

/** Conservative short-only replay with next-open fills and the same report contract as long replay. */
public final class ShortReplayBacktester {
    private ShortReplayBacktester() {}

    public static ReplayBacktester.Report run(List<Candle> candles, StrategyType strategy, double initial,
                                              BacktestConfig config) {
        if (candles == null || candles.size() < 70 || strategy == null || !Double.isFinite(initial) || initial <= 0)
            throw new IllegalArgumentException("Invalid short backtest inputs");
        double cash = initial, qty = 0, entry = 0, stop = 0, target = 0, entryCost = 0, entryFee = 0, fees = 0;
        int entryIndex = -1;
        int cooldownUntil = -1;
        double breakEvenTrigger = Double.NaN;
        double entryAdx = Double.NaN, entryRsi = Double.NaN, entryRelativeVolume = Double.NaN, entryEmaDistance = Double.NaN;
        String entryRegime = "UNKNOWN";
        List<ReplayBacktester.Trade> trades = new ArrayList<>();
        List<Double> equityCurve = new ArrayList<>();
        List<Double> exposureCurve = new ArrayList<>();
        PerformanceMetrics.DrawdownTracker drawdown = new PerformanceMetrics.DrawdownTracker(initial);
        for (int i = 62; i < candles.size(); i++) {
            Candle current = candles.get(i);
            double open = current.open().doubleValue(), high = current.high().doubleValue(), low = current.low().doubleValue();
            if (qty > 0) {
                double exit = Double.NaN; String reason = null;
                if (config.breakEvenAfterOneAtr() && candles.get(i - 1).low().doubleValue() <= breakEvenTrigger)
                    stop = Math.min(stop, entry);
                if (high >= stop) {
                    boolean atBreakEven = config.breakEvenAfterOneAtr() && stop == entry;
                    exit = (atBreakEven ? Math.max(open, stop) : stop) * (1 + config.slippage());
                    reason = atBreakEven ? (open > stop ? "BREAKEVEN_STOP_GAP" : "BREAKEVEN_STOP") : "STOP";
                }
                else if (low <= target) { exit = target * (1 - config.slippage()); reason = "TARGET"; }
                else if (!Boolean.getBoolean("research.disableCrossoverExit") && CrossoverSignalPolicy.decision(candles, i - 1, strategy) == CrossoverSignalPolicy.Decision.BUY) {
                    exit = open * (1 + config.slippage()); reason = "BULLISH_CROSS";
                }
                if (reason != null) {
                    double gross = qty * (entry - exit), exitFee = qty * exit * config.fee();
                    double pnl = gross - exitFee - entryCost;
                    // Entry fees were already deducted when the short was opened.
                    // On close, realize only the short price difference and exit fee.
                    cash += gross - exitFee; fees += exitFee;
                    trades.add(new ReplayBacktester.Trade(entryIndex, i, candles.get(entryIndex).openTime(), current.openTime(),
                        entry, stop, target, exit, -qty, entryFee, exitFee, pnl, reason,
                        entryAdx, entryRsi, entryRelativeVolume, entryEmaDistance, entryRegime));
                    if (reason.contains("STOP")) cooldownUntil = i + config.cooldownAfterStopCandles();
                    qty = 0;
                }
                if (qty > 0 && config.maxHoldingCandles() > 0 && i - entryIndex >= config.maxHoldingCandles()) {
                    double timeExit = open * (1 + config.slippage());
                    double gross = qty * (entry - timeExit), exitFee = qty * timeExit * config.fee();
                    double pnl = gross - exitFee - entryCost;
                    cash += gross - exitFee; fees += exitFee;
                    trades.add(new ReplayBacktester.Trade(entryIndex, i, candles.get(entryIndex).openTime(), current.openTime(),
                        entry, stop, target, timeExit, -qty, entryFee, exitFee, pnl, "TIME_EXIT",
                        entryAdx, entryRsi, entryRelativeVolume, entryEmaDistance, entryRegime));
                    qty = 0;
                }
                if (qty > 0 && config.trailingStopAtr() > 0) {
                    double trail = current.low().doubleValue() + config.trailingStopAtr() * atr(candles, i, 14);
                    if (Double.isFinite(trail)) stop = Math.min(stop, trail);
                }
            }
            if (qty == 0 && i > cooldownUntil && config.entrySpacingElapsed(entryIndex, i)
                && (Boolean.getBoolean("research.donchianEntry") ? donchianEntry(candles, i - 1) : eligibleShortEntry(candles, i - 1, strategy, config))) {
                double fill = open * (1 - config.slippage());
                double atr = atr(candles, i - 1, 14), distance = config.stopAtr() * atr;
                stop = fill + distance;
                target = fill - config.exitTargetAtr() * atr;
                double riskPerUnit = stop * (1 + config.fee()) - fill * (1 - config.fee());
                if (atr > 0 && riskPerUnit > 0 && config.targetCoversCosts(atr, candles.get(i - 1).close().doubleValue())) {
                    qty = Math.min((cash * config.riskPercent() / 100) / riskPerUnit,
                        cash / (fill * (1 + config.fee())));
                    if (qty > 0 && Double.isFinite(qty)) {
                        entry = fill; entryIndex = i; entryCost = qty * fill * config.fee();
                        breakEvenTrigger = fill - atr;
                        entryAdx = adx(candles, i - 1, 14);
                        entryRsi = Indicators.rsi(candles.subList(0, i), 14).doubleValue();
                        entryRelativeVolume = relativeVolume(candles, i - 1);
                        entryEmaDistance = emaDistance(candles, i - 1, strategy);
                        entryRegime = higherTrend(candles, i - 1, strategy) ? "BULLISH" : "BEARISH_OR_NEUTRAL";
                        entryFee = entryCost; fees += entryFee; cash -= entryCost;
                    }
                }
            }
            double equity = cash + (qty > 0 ? qty * (entry - current.close().doubleValue()) : 0);
            drawdown.observe(Math.max(0, equity));
            equityCurve.add(equity);
            exposureCurve.add(qty > 0 ? qty * current.open().doubleValue() : 0);
        }
        double finalClose = candles.get(candles.size() - 1).close().doubleValue();
        double finalEquity = cash + (qty > 0 ? qty * (entry - finalClose) : 0);
        PerformanceMetrics.TradeMetrics metrics = PerformanceMetrics.trades(trades);
        double buyHold = BenchmarkMetrics.buyAndHoldPercent(candles);
        return new ReplayBacktester.Report(strategy.name() + "_SHORT", candles.size(), initial, finalEquity,
            100 * (finalEquity / initial - 1), buyHold, trades.size(),
            BenchmarkMetrics.randomLongFlatPercent(candles, 42, .5), metrics.winRatePercent(), metrics.profitFactor(),
            drawdown.maxDrawdownPercent(), fees, metrics.expectancy(), metrics.averageGain(), metrics.averageLoss(),
            metrics.averageDurationSeconds(), metrics.maxConsecutiveLosses(), List.copyOf(trades),
            "Short-only historical simulation; next-open fills, conservative stop-first policy.", List.copyOf(equityCurve), List.copyOf(exposureCurve));
    }

    private static double atr(List<Candle> candles, int end, int period) {
        double total = 0;
        for (int i = end - period + 1; i <= end; i++) {
            double high = candles.get(i).high().doubleValue(), low = candles.get(i).low().doubleValue();
            double previous = candles.get(i - 1).close().doubleValue();
            total += Math.max(high - low, Math.max(Math.abs(high - previous), Math.abs(low - previous)));
        }
        return total / period;
    }

    /** Short-side filters are deliberately asymmetric: shorts require a bearish regime. */
    private static boolean eligibleShortEntry(List<Candle> candles, int end, StrategyType strategy,
                                               BacktestConfig config) {
        int signalEnd = end - config.entryConfirmationCandles();
        if (signalEnd < 0 || (config.pullbackEntry() ? !pullbackShort(candles, signalEnd, strategy, config.pullbackRejection(), config.shallowPullback())
            : CrossoverSignalPolicy.decision(candles, signalEnd, strategy) != CrossoverSignalPolicy.Decision.EXIT))
            return false;
        if (config.entryConfirmationCandles() > 0) {
            double close = candles.get(end).close().doubleValue();
            double fast = Indicators.ema(candles.subList(0, end + 1), CrossoverSignalPolicy.fastPeriod(strategy)).doubleValue();
            double slow = Indicators.ema(candles.subList(0, end + 1), CrossoverSignalPolicy.slowPeriod(strategy)).doubleValue();
            if (close >= fast || fast >= slow) return false;
            if (config.nearConfirmation() && fast - close > .5 * atr(candles, end, 14)) return false;
        }
        if (config.adxFilter() && config.rsiFilter() && config.volumeFilter() && !momentumShort(candles, end, strategy)) return false;
        double close = candles.get(end).close().doubleValue();
        double ema = Indicators.ema(candles.subList(0, end + 1), CrossoverSignalPolicy.fastPeriod(strategy)).doubleValue();
        if (config.maxEmaDistancePercent() < Double.POSITIVE_INFINITY &&
            100 * Math.abs(close - ema) / ema > config.maxEmaDistancePercent()) return false;
        if (config.rsiFilter()) {
            double rsi = Indicators.rsi(candles.subList(0, end + 1), 14).doubleValue();
            if (rsi < config.shortMinRsi() || rsi > config.shortMaxRsi()) return false;
        }
        if (config.volumeFilter()) {
            double average = Indicators.averageQuoteVolume(candles.subList(0, end + 1), Math.min(20, end + 1)).doubleValue();
            if (candles.get(end).quoteVolume().doubleValue() <= average) return false;
            if (relativeVolume(candles, end) > config.maxRelativeVolume()) return false;
        }
        if (Double.isFinite(config.maxEntryRangeAtr()) &&
            Math.abs(candles.get(end).close().doubleValue() - Indicators.ema(candles.subList(0, end + 1), CrossoverSignalPolicy.fastPeriod(strategy)).doubleValue()) /
                atr(candles, end, 14) > config.maxEntryRangeAtr()) return false;
        if (config.maxEntryRangeAtr() > 1000 && config.maxEntryRangeAtr() < 10000 && end >= 4) {
            int fast = CrossoverSignalPolicy.fastPeriod(strategy);
            double slopeEma = Indicators.ema(candles.subList(0, end + 1), fast).doubleValue();
            double priorEma = Indicators.ema(candles.subList(0, end - 3), fast).doubleValue();
            if (slopeEma >= priorEma) return false;
        }
        if (Double.isFinite(config.maxEntryRangeAtr()) && config.maxEntryRangeAtr() > 10000 && end >= 64) {
            double currentAtr = atr(candles, end, 14), meanAtr = 0;
            for (int j = end - 50; j < end; j++) meanAtr += atr(candles, j, 14);
            meanAtr /= 50;
            if (meanAtr <= 0 || currentAtr / meanAtr < config.maxEntryRangeAtr() - 10000) return false;
        }
        if (config.adxFilter() && adx(candles, end, 14) < config.minAdx()) return false;
        if ((config.higherTimeframeTrend() || config.avoidBearishRegime()) && higherTrend(candles, end, strategy))
            return false;
        return true;
    }

    private static boolean donchianEntry(List<Candle> candles, int end) {
        if (end < 20) return false;
        double high = Double.NEGATIVE_INFINITY, low = Double.POSITIVE_INFINITY;
        for (int j = end - 20; j < end; j++) { high = Math.max(high, candles.get(j).high().doubleValue()); low = Math.min(low, candles.get(j).low().doubleValue()); }
        boolean longBreak = candles.get(end).high().doubleValue() > high && candles.get(end).close().doubleValue() > high;
        boolean shortBreak = candles.get(end).low().doubleValue() < low && candles.get(end).close().doubleValue() < low;
        return shortBreak && !longBreak;
    }

    private static boolean pullbackShort(List<Candle> candles, int end, StrategyType strategy, boolean rejection, boolean shallow) {
        if (end < 22) return false;
        int fastPeriod = CrossoverSignalPolicy.fastPeriod(strategy);
        double fast = Indicators.ema(candles.subList(0, end + 1), fastPeriod).doubleValue();
        double slow = Indicators.ema(candles.subList(0, end + 1), CrossoverSignalPolicy.slowPeriod(strategy)).doubleValue();
        double previousFast = Indicators.ema(candles.subList(0, end), fastPeriod).doubleValue();
        Candle pullback = candles.get(end - 1);
        double range = pullback.high().doubleValue() - pullback.low().doubleValue();
        boolean rejected = !rejection || (range > 0 && pullback.close().doubleValue() <= pullback.high().doubleValue() - .75 * range);
        double atr = atr(candles, end - 1, 14);
        boolean depthOk = !shallow || pullback.high().doubleValue() - previousFast <= .5 * atr;
        return fast < slow && pullback.high().doubleValue() >= previousFast && rejected && depthOk
            && candles.get(end).close().doubleValue() < fast;
    }

    private static boolean momentumShort(List<Candle> candles, int end, StrategyType strategy) {
        if (end < 22) return false;
        double currentAdx = adx(candles, end, 14), previousAdx = adx(candles, end - 1, 14);
        double rsi = Indicators.rsi(candles.subList(0, end + 1), 14).doubleValue();
        double fast = Indicators.ema(candles.subList(0, end + 1), CrossoverSignalPolicy.fastPeriod(strategy)).doubleValue();
        double previousFast = Indicators.ema(candles.subList(0, end), CrossoverSignalPolicy.fastPeriod(strategy)).doubleValue();
        return currentAdx > previousAdx && rsi < 50 && fast < previousFast && relativeVolume(candles, end) >= 1.0;
    }

    private static boolean higherTrend(List<Candle> candles, int end, StrategyType strategy) {
        int step = strategy == StrategyType.DAY ? 4 : 6;
        List<Candle> sampled = new ArrayList<>();
        for (int i = step - 1; i <= end; i += step) sampled.add(candles.get(i));
        if (sampled.size() < 21) return false;
        return Indicators.ema(sampled, 9).compareTo(Indicators.ema(sampled, 21)) > 0;
    }

    private static double adx(List<Candle> candles, int end, int period) {
        if (end < period * 2) return 0;
        double tr = 0, movement = 0;
        for (int i = end - period + 1; i <= end; i++) {
            double high = candles.get(i).high().doubleValue(), low = candles.get(i).low().doubleValue();
            double previous = candles.get(i - 1).close().doubleValue();
            tr += Math.max(high - low, Math.max(Math.abs(high - previous), Math.abs(low - previous)));
            movement += Math.abs(candles.get(i).close().doubleValue() - previous);
        }
        return tr == 0 ? 0 : 100 * movement / tr;
    }

    private static double relativeVolume(List<Candle> candles, int end) {
        int from = Math.max(0, end - 19);
        double average = candles.subList(from, end + 1).stream().mapToDouble(x -> x.quoteVolume().doubleValue()).average().orElse(0);
        return average == 0 ? 0 : candles.get(end).quoteVolume().doubleValue() / average;
    }

    private static double emaDistance(List<Candle> candles, int end, StrategyType strategy) {
        double close = candles.get(end).close().doubleValue();
        double ema = Indicators.ema(candles.subList(0, end + 1), CrossoverSignalPolicy.fastPeriod(strategy)).doubleValue();
        return ema == 0 ? 0 : 100 * Math.abs(close - ema) / ema;
    }
}
