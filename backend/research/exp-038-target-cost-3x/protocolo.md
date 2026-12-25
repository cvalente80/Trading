# EXP-038 — Filtro de alvo mínimo a 3× o custo

## Hipótese

Exigir que o alvo ATR cubra pelo menos `3×` o custo round-trip pode remover sinais cujo ganho potencial é demasiado pequeno para compensar fees e slippage.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidata: `minTargetCostMultiple = 3,0`; referência: `2,0`.
- Restantes parâmetros idênticos ao EXP-037: long + short, EMA 9/21, confirmação `0`, stop `2 ATR`, alvo `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, filtro RSI desativado, sem trailing/time exit, cooldown `0`, sem pullback e sem espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover (notional executado estimado por `fees / fee`).
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
