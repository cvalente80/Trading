package dev.cvalente.trading.research;

/** Explicit research controls; defaults preserve the original crossover replay. */
public record BacktestConfig(double riskPercent, double fee, double slippage,
                             boolean higherTimeframeTrend, boolean adxFilter, boolean rsiFilter, boolean volumeFilter,
                             boolean avoidBearishRegime, boolean enableShort, double trailingStopAtr, int maxHoldingCandles,
                             double maxEmaDistancePercent, double minAdx, double minRsi, double maxRsi,
                             int entryConfirmationCandles, double stopAtr, double targetAtr, int cooldownAfterStopCandles,
                             double shortMinRsi, double shortMaxRsi, double maxRelativeVolume, double maxEntryRangeAtr,
                             boolean pullbackEntry, int minEntrySpacingCandles, double minTargetCostMultiple,
                             double extraExitTargetAtr, boolean breakEvenAfterOneAtr, boolean pullbackRejection,
                             boolean shallowPullback, boolean nearConfirmation) {
    public BacktestConfig(double riskPercent, double fee, double slippage, boolean higherTimeframeTrend, boolean adxFilter,
                          boolean rsiFilter, boolean volumeFilter, boolean avoidBearishRegime, boolean enableShort,
                          double trailingStopAtr, int maxHoldingCandles, double maxEmaDistancePercent, double minAdx,
                          double minRsi, double maxRsi) {
        this(riskPercent, fee, slippage, higherTimeframeTrend, adxFilter, rsiFilter, volumeFilter, avoidBearishRegime,
            enableShort, trailingStopAtr, maxHoldingCandles, maxEmaDistancePercent, minAdx, minRsi, maxRsi,
            0, 2, 4, 0, 32, 55, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, false);
    }
    public BacktestConfig(double riskPercent, double fee, double slippage, boolean higherTimeframeTrend, boolean adxFilter,
                          boolean rsiFilter, boolean volumeFilter, boolean avoidBearishRegime, boolean enableShort,
                          double trailingStopAtr, int maxHoldingCandles, double maxEmaDistancePercent, double minAdx,
                          double minRsi, double maxRsi, int entryConfirmationCandles, double stopAtr, double targetAtr,
                          int cooldownAfterStopCandles, double shortMinRsi, double shortMaxRsi,
                          double maxRelativeVolume, double maxEntryRangeAtr) {
        this(riskPercent, fee, slippage, higherTimeframeTrend, adxFilter, rsiFilter, volumeFilter, avoidBearishRegime,
            enableShort, trailingStopAtr, maxHoldingCandles, maxEmaDistancePercent, minAdx, minRsi, maxRsi,
            entryConfirmationCandles, stopAtr, targetAtr, cooldownAfterStopCandles, shortMinRsi, shortMaxRsi,
            maxRelativeVolume, maxEntryRangeAtr, false);
    }
    public BacktestConfig(double riskPercent, double fee, double slippage, boolean higherTimeframeTrend, boolean adxFilter,
                          boolean rsiFilter, boolean volumeFilter, boolean avoidBearishRegime, boolean enableShort,
                          double trailingStopAtr, int maxHoldingCandles, double maxEmaDistancePercent, double minAdx,
                          double minRsi, double maxRsi, int entryConfirmationCandles, double stopAtr, double targetAtr,
                          int cooldownAfterStopCandles, double shortMinRsi, double shortMaxRsi,
                          double maxRelativeVolume, double maxEntryRangeAtr, boolean pullbackEntry) {
        this(riskPercent, fee, slippage, higherTimeframeTrend, adxFilter, rsiFilter, volumeFilter, avoidBearishRegime,
            enableShort, trailingStopAtr, maxHoldingCandles, maxEmaDistancePercent, minAdx, minRsi, maxRsi,
            entryConfirmationCandles, stopAtr, targetAtr, cooldownAfterStopCandles, shortMinRsi, shortMaxRsi,
            maxRelativeVolume, maxEntryRangeAtr, pullbackEntry, 0);
    }

    public BacktestConfig(double riskPercent, double fee, double slippage, boolean higherTimeframeTrend, boolean adxFilter,
                          boolean rsiFilter, boolean volumeFilter, boolean avoidBearishRegime, boolean enableShort,
                          double trailingStopAtr, int maxHoldingCandles, double maxEmaDistancePercent, double minAdx,
                          double minRsi, double maxRsi, int entryConfirmationCandles, double stopAtr, double targetAtr,
                          int cooldownAfterStopCandles, double shortMinRsi, double shortMaxRsi,
                          double maxRelativeVolume, double maxEntryRangeAtr, boolean pullbackEntry, int minEntrySpacingCandles) {
        this(riskPercent, fee, slippage, higherTimeframeTrend, adxFilter, rsiFilter, volumeFilter, avoidBearishRegime,
            enableShort, trailingStopAtr, maxHoldingCandles, maxEmaDistancePercent, minAdx, minRsi, maxRsi,
            entryConfirmationCandles, stopAtr, targetAtr, cooldownAfterStopCandles, shortMinRsi, shortMaxRsi,
            maxRelativeVolume, maxEntryRangeAtr, pullbackEntry, minEntrySpacingCandles, 0);
    }

    public BacktestConfig(double riskPercent, double fee, double slippage, boolean higherTimeframeTrend, boolean adxFilter,
                          boolean rsiFilter, boolean volumeFilter, boolean avoidBearishRegime, boolean enableShort,
                          double trailingStopAtr, int maxHoldingCandles, double maxEmaDistancePercent, double minAdx,
                          double minRsi, double maxRsi, int entryConfirmationCandles, double stopAtr, double targetAtr,
                          int cooldownAfterStopCandles, double shortMinRsi, double shortMaxRsi,
                          double maxRelativeVolume, double maxEntryRangeAtr, boolean pullbackEntry, int minEntrySpacingCandles,
                          double minTargetCostMultiple) {
        this(riskPercent, fee, slippage, higherTimeframeTrend, adxFilter, rsiFilter, volumeFilter, avoidBearishRegime,
            enableShort, trailingStopAtr, maxHoldingCandles, maxEmaDistancePercent, minAdx, minRsi, maxRsi,
            entryConfirmationCandles, stopAtr, targetAtr, cooldownAfterStopCandles, shortMinRsi, shortMaxRsi,
            maxRelativeVolume, maxEntryRangeAtr, pullbackEntry, minEntrySpacingCandles, minTargetCostMultiple, 0);
    }

    public BacktestConfig(double riskPercent, double fee, double slippage, boolean higherTimeframeTrend, boolean adxFilter,
                          boolean rsiFilter, boolean volumeFilter, boolean avoidBearishRegime, boolean enableShort,
                          double trailingStopAtr, int maxHoldingCandles, double maxEmaDistancePercent, double minAdx,
                          double minRsi, double maxRsi, int entryConfirmationCandles, double stopAtr, double targetAtr,
                          int cooldownAfterStopCandles, double shortMinRsi, double shortMaxRsi,
                          double maxRelativeVolume, double maxEntryRangeAtr, boolean pullbackEntry, int minEntrySpacingCandles,
                          double minTargetCostMultiple, double extraExitTargetAtr) {
        this(riskPercent, fee, slippage, higherTimeframeTrend, adxFilter, rsiFilter, volumeFilter, avoidBearishRegime,
            enableShort, trailingStopAtr, maxHoldingCandles, maxEmaDistancePercent, minAdx, minRsi, maxRsi,
            entryConfirmationCandles, stopAtr, targetAtr, cooldownAfterStopCandles, shortMinRsi, shortMaxRsi,
            maxRelativeVolume, maxEntryRangeAtr, pullbackEntry, minEntrySpacingCandles, minTargetCostMultiple, extraExitTargetAtr, false);
    }

    public BacktestConfig(double riskPercent, double fee, double slippage, boolean higherTimeframeTrend, boolean adxFilter,
                          boolean rsiFilter, boolean volumeFilter, boolean avoidBearishRegime, boolean enableShort,
                          double trailingStopAtr, int maxHoldingCandles, double maxEmaDistancePercent, double minAdx,
                          double minRsi, double maxRsi, int entryConfirmationCandles, double stopAtr, double targetAtr,
                          int cooldownAfterStopCandles, double shortMinRsi, double shortMaxRsi,
                          double maxRelativeVolume, double maxEntryRangeAtr, boolean pullbackEntry, int minEntrySpacingCandles,
                          double minTargetCostMultiple, double extraExitTargetAtr, boolean breakEvenAfterOneAtr) {
        this(riskPercent, fee, slippage, higherTimeframeTrend, adxFilter, rsiFilter, volumeFilter, avoidBearishRegime,
            enableShort, trailingStopAtr, maxHoldingCandles, maxEmaDistancePercent, minAdx, minRsi, maxRsi,
            entryConfirmationCandles, stopAtr, targetAtr, cooldownAfterStopCandles, shortMinRsi, shortMaxRsi,
            maxRelativeVolume, maxEntryRangeAtr, pullbackEntry, minEntrySpacingCandles, minTargetCostMultiple,
            extraExitTargetAtr, breakEvenAfterOneAtr, false);
    }

    public BacktestConfig(double riskPercent, double fee, double slippage, boolean higherTimeframeTrend, boolean adxFilter,
                          boolean rsiFilter, boolean volumeFilter, boolean avoidBearishRegime, boolean enableShort,
                          double trailingStopAtr, int maxHoldingCandles, double maxEmaDistancePercent, double minAdx,
                          double minRsi, double maxRsi, int entryConfirmationCandles, double stopAtr, double targetAtr,
                          int cooldownAfterStopCandles, double shortMinRsi, double shortMaxRsi,
                          double maxRelativeVolume, double maxEntryRangeAtr, boolean pullbackEntry, int minEntrySpacingCandles,
                          double minTargetCostMultiple, double extraExitTargetAtr, boolean breakEvenAfterOneAtr,
                          boolean pullbackRejection) {
        this(riskPercent, fee, slippage, higherTimeframeTrend, adxFilter, rsiFilter, volumeFilter, avoidBearishRegime,
            enableShort, trailingStopAtr, maxHoldingCandles, maxEmaDistancePercent, minAdx, minRsi, maxRsi,
            entryConfirmationCandles, stopAtr, targetAtr, cooldownAfterStopCandles, shortMinRsi, shortMaxRsi,
            maxRelativeVolume, maxEntryRangeAtr, pullbackEntry, minEntrySpacingCandles, minTargetCostMultiple,
            extraExitTargetAtr, breakEvenAfterOneAtr, pullbackRejection, false);
    }

    public BacktestConfig(double riskPercent, double fee, double slippage, boolean higherTimeframeTrend, boolean adxFilter,
                          boolean rsiFilter, boolean volumeFilter, boolean avoidBearishRegime, boolean enableShort,
                          double trailingStopAtr, int maxHoldingCandles, double maxEmaDistancePercent, double minAdx,
                          double minRsi, double maxRsi, int entryConfirmationCandles, double stopAtr, double targetAtr,
                          int cooldownAfterStopCandles, double shortMinRsi, double shortMaxRsi,
                          double maxRelativeVolume, double maxEntryRangeAtr, boolean pullbackEntry, int minEntrySpacingCandles,
                          double minTargetCostMultiple, double extraExitTargetAtr, boolean breakEvenAfterOneAtr,
                          boolean pullbackRejection, boolean shallowPullback) {
        this(riskPercent, fee, slippage, higherTimeframeTrend, adxFilter, rsiFilter, volumeFilter, avoidBearishRegime,
            enableShort, trailingStopAtr, maxHoldingCandles, maxEmaDistancePercent, minAdx, minRsi, maxRsi,
            entryConfirmationCandles, stopAtr, targetAtr, cooldownAfterStopCandles, shortMinRsi, shortMaxRsi,
            maxRelativeVolume, maxEntryRangeAtr, pullbackEntry, minEntrySpacingCandles, minTargetCostMultiple,
            extraExitTargetAtr, breakEvenAfterOneAtr, pullbackRejection, shallowPullback, false);
    }

    public double exitTargetAtr() {
        return targetAtr + extraExitTargetAtr;
    }

    public boolean targetCoversCosts(double atr, double confirmationClose) {
        double roundTripCost = confirmationClose * (2 * (fee + slippage));
        return targetAtr * atr >= minTargetCostMultiple * roundTripCost;
    }

    public boolean entrySpacingElapsed(int lastEntryIndex, int index) {
        return lastEntryIndex < 0 || index - lastEntryIndex >= minEntrySpacingCandles;
    }

    public BacktestConfig {
        if (!Double.isFinite(targetAtr + extraExitTargetAtr) || extraExitTargetAtr < 0 ||
            !Double.isFinite(minTargetCostMultiple) || minTargetCostMultiple < 0 ||
            !Double.isFinite(riskPercent) || riskPercent <= 0 || riskPercent > 5 || !Double.isFinite(fee) || fee < 0 || fee >= .1 ||
            !Double.isFinite(slippage) || slippage < 0 || slippage >= .1 || Double.isNaN(trailingStopAtr) || trailingStopAtr < 0 ||
            minEntrySpacingCandles < 0 || maxHoldingCandles < 0 || Double.isNaN(maxEmaDistancePercent) || maxEmaDistancePercent < 0 || !Double.isFinite(minAdx) ||
            !Double.isFinite(minRsi) || !Double.isFinite(maxRsi) || minRsi < 0 || maxRsi > 100 || minRsi > maxRsi ||
            entryConfirmationCandles < 0 || entryConfirmationCandles > 3 || !Double.isFinite(stopAtr) || stopAtr <= 0 ||
            !Double.isFinite(targetAtr) || targetAtr <= 0 || cooldownAfterStopCandles < 0 || !Double.isFinite(shortMinRsi) ||
            !Double.isFinite(shortMaxRsi) || shortMinRsi < 0 || shortMaxRsi > 100 || shortMinRsi > shortMaxRsi ||
            Double.isNaN(maxRelativeVolume) || maxRelativeVolume <= 0 || Double.isNaN(maxEntryRangeAtr) || maxEntryRangeAtr <= 0)
            throw new IllegalArgumentException("Invalid backtest configuration");
    }
    public static BacktestConfig defaults(double riskPercent, double fee, double slippage) {
        return new BacktestConfig(riskPercent, fee, slippage, false, false, false, false, false, false, 0, 0,
            Double.POSITIVE_INFINITY, 20, 45, 68);
    }
    public static BacktestConfig conservative(double fee, double slippage) { return defaults(.5, fee, slippage); }
    public String canonicalForm() {
        return "riskPercent=" + riskPercent + ",fee=" + fee + ",slippage=" + slippage + ",higherTimeframeTrend=" + higherTimeframeTrend
            + ",adxFilter=" + adxFilter + ",rsiFilter=" + rsiFilter + ",volumeFilter=" + volumeFilter
            + ",avoidBearishRegime=" + avoidBearishRegime + ",enableShort=" + enableShort + ",pullbackEntry=" + pullbackEntry
            + ",trailingStopAtr=" + trailingStopAtr + ",maxHoldingCandles=" + maxHoldingCandles + ",maxEmaDistancePercent=" + maxEmaDistancePercent
            + ",minAdx=" + minAdx + ",minRsi=" + minRsi + ",maxRsi=" + maxRsi + ",entryConfirmationCandles=" + entryConfirmationCandles
            + ",stopAtr=" + stopAtr + ",targetAtr=" + targetAtr + ",cooldownAfterStopCandles=" + cooldownAfterStopCandles
            + ",shortMinRsi=" + shortMinRsi + ",shortMaxRsi=" + shortMaxRsi + ",maxRelativeVolume=" + maxRelativeVolume
            + ",maxEntryRangeAtr=" + maxEntryRangeAtr
            + (minEntrySpacingCandles == 0 ? "" : ",minEntrySpacingCandles=" + minEntrySpacingCandles)
            + (minTargetCostMultiple == 0 ? "" : ",minTargetCostMultiple=" + minTargetCostMultiple)
            + (extraExitTargetAtr == 0 ? "" : ",extraExitTargetAtr=" + extraExitTargetAtr)
            + (breakEvenAfterOneAtr ? ",breakEvenAfterOneAtr=true" : "");
    }
}
