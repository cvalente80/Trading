# EXP-041 — Espaçamento mínimo de 24 velas entre entradas

## Hipótese

Impor um intervalo mínimo de `24` velas de 15 minutos entre entradas na mesma direção pode reduzir reentradas imediatas e custos, preservando mais oportunidades do que o espaçamento de 48 velas.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidata: `minEntrySpacingCandles = 24`; referência: `0`.
- Restantes parâmetros idênticos ao EXP-040: long + short, EMA 9/21, confirmação `0`, stop `2 ATR`, alvo `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, filtro RSI desativado, filtro de custo `2×`, sem trailing/time exit, cooldown e pullback.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover (notional executado estimado por `fees / fee`).
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
