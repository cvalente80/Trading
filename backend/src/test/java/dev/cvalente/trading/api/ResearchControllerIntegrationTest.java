package dev.cvalente.trading.api;

import dev.cvalente.trading.domain.Candle;
import dev.cvalente.trading.market.CandleHistoryService;
import dev.cvalente.trading.research.BacktestHistoryService;
import dev.cvalente.trading.research.ReplayBacktester;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.junit.jupiter.api.BeforeEach;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ResearchControllerIntegrationTest {
    MockMvc mvc;
    CandleHistoryService candles;
    BacktestHistoryService history;

    @BeforeEach void setUp() {
        candles = mock(CandleHistoryService.class);
        history = mock(BacktestHistoryService.class);
        mvc = MockMvcBuilders.standaloneSetup(new ResearchController(candles, history))
            .setControllerAdvice(new ApiExceptionHandler()).build();
    }

    @Test void backtestEndpointAcceptsResearchConfigurationAndReturnsMetrics() throws Exception {
        when(candles.load("BTCUSDT", "15m", 100)).thenReturn(new CandleHistoryService.History(flatCandles(100), 0, 100, true));
        when(history.save(eq("BTCUSDT"), eq("15m"), eq(.001), eq(.0005), any(), any())).thenReturn(17L);

        mvc.perform(get("/api/v1/research/backtest")
                .param("symbol", "BTCUSDT").param("strategy", "DAY").param("candles", "100")
                .param("riskPercent", ".5").param("fee", ".001").param("slippage", ".0005")
                .param("higherTimeframeTrend", "true").param("adxFilter", "true")
                .param("rsiFilter", "true").param("volumeFilter", "true")
                .param("maxEmaDistancePercent", "3").param("enableShort", "true")
                .param("trailingStopAtr", "2").param("maxHoldingCandles", "12"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(17))
            .andExpect(jsonPath("$.report.strategy").value("DAY_SHORT"))
            .andExpect(jsonPath("$.report.expectancy").value(0))
            .andExpect(jsonPath("$.report.randomBenchmarkPercent").exists());
        verify(history).save(eq("BTCUSDT"), eq("15m"), eq(.001), eq(.0005), any(), any());
    }

    @Test void incompleteHistoryIsReturnedAsBadRequest() throws Exception {
        when(candles.load("ETHUSDT", "4h", 100)).thenReturn(new CandleHistoryService.History(List.of(), 0, 0, false));
        mvc.perform(get("/api/v1/research/backtest").param("symbol", "ETHUSDT")
                .param("strategy", "SWING").param("candles", "100"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Cannot backtest incomplete candle history"));
    }

    @Test void historyEndpointsReturnSavedRunsAndDetails() throws Exception {
        var report = ReplayBacktester.run(flatCandles(100), dev.cvalente.trading.domain.StrategyType.DAY,
            10_000, .5, .001, .0005);
        var summary = new BacktestHistoryService.RunSummary(17L, Instant.EPOCH, "BTCUSDT", "DAY", "15m", 100,
            .001, .0005, 10_000, 10_000, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0);
        when(history.recent()).thenReturn(List.of(summary));
        when(history.detail(17L)).thenReturn(new BacktestHistoryService.RunDetails(summary, report.trades(), report.note()));
        mvc.perform(get("/api/v1/research/backtests")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value(17));
        mvc.perform(get("/api/v1/research/backtests/17")).andExpect(status().isOk())
            .andExpect(jsonPath("$.summary.expectancy").value(0));
    }

    @Test void comparisonEndpointReturnsThreeReports() throws Exception {
        when(candles.load("BTCUSDT", "15m", 100)).thenReturn(new CandleHistoryService.History(flatCandles(100), 0, 100, true));
        mvc.perform(get("/api/v1/research/backtest/compare").param("candles", "100").param("riskPercent", ".5"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.longOnly.strategy").value("DAY"))
            .andExpect(jsonPath("$.shortOnly.strategy").value("DAY_SHORT"))
            .andExpect(jsonPath("$.combined.strategy").value("DAY_LONG_SHORT"));
    }

    @Test void multiWindowWalkForwardUsesContiguousNonOverlappingWindows() throws Exception {
        var end = Instant.parse("2026-05-01T00:00:00Z");
        when(candles.load("BTCUSDT", "15m", 700, end))
            .thenReturn(new CandleHistoryService.History(flatCandles(700), 0, 700, true));

        mvc.perform(get("/api/v1/research/walk-forward/multi-window")
                .param("symbols", "BTCUSDT").param("strategy", "DAY")
                .param("candlesPerWindow", "350").param("windows", "2")
                .param("pullbackEntry", "true").param("endExclusive", end.toString()))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.windows").value(2))
            .andExpect(jsonPath("$.cells.length()").value(6))
            .andExpect(jsonPath("$.cells[0].window").value(1))
            .andExpect(jsonPath("$.cells[0].cell.configuration").value("PULLBACK_BASELINE"))
            .andExpect(jsonPath("$.cells[3].window").value(2));
    }

    @Test void walkForwardExposesStandaloneVolumeFilterWithSpacing() throws Exception {
        when(candles.load("BTCUSDT", "15m", 500, null))
            .thenReturn(new CandleHistoryService.History(flatCandles(500), 0, 500, true));
        mvc.perform(get("/api/v1/research/walk-forward")
                .param("symbols", "BTCUSDT").param("candles", "500")
                .param("pullbackEntry", "true").param("minEntrySpacingCandles", "96")
                .param("volumeFilter", "true"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.cells[2].configuration").value("PULLBACK_BASELINE_VOLUME_SPACING_96"));
    }

    @Test void tradesCsvEndpointReturnsHeaderAndTradeRows() throws Exception {
        var trade = new ReplayBacktester.Trade(1, 2, Instant.EPOCH, Instant.ofEpochSecond(900),
            100, 95, 110, 108, 1, .1, .1, 7.8, "BEARISH_CROSS");
        var summary = new BacktestHistoryService.RunSummary(19L, Instant.EPOCH, "BTCUSDT", "DAY", "15m", 100,
            .001, .0005, 10_000, 10_007.8, .078, 2, 1, 100, 2, 0, 0,
            7.8, 7.8, 0, 900, 0, 0);
        when(history.detail(19L)).thenReturn(new BacktestHistoryService.RunDetails(summary, List.of(trade), "note"));
        mvc.perform(get("/api/v1/research/backtests/19/trades.csv"))
            .andExpect(status().isOk())
            .andExpect(content().contentTypeCompatibleWith("text/csv"))
            .andExpect(content().string(org.hamcrest.Matchers.containsString("entryIndex,exitIndex")))
            .andExpect(content().string(org.hamcrest.Matchers.containsString("BEARISH_CROSS")));
    }

    private static List<Candle> flatCandles(int count) {
        List<Candle> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            BigDecimal p = BigDecimal.valueOf(100);
            result.add(new Candle(Instant.ofEpochSecond(i * 900L), p, p.add(BigDecimal.ONE), p.subtract(BigDecimal.ONE), p,
                BigDecimal.TEN, p.multiply(BigDecimal.TEN)));
        }
        return result;
    }
}
