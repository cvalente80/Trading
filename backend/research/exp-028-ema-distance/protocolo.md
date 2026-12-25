# EXP-028 — Distância máxima da entrada à EMA em ATR

## Hipótese

Evitar entradas cujo fecho esteja mais de `1,0` ou `1,5 ATR` afastado da EMA rápida pode reduzir sinais tardios. A referência não impõe limite (`∞`).

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidatas: distância máxima de `1,0 ATR` e `1,5 ATR` à EMA rápida; referência `∞`.
- Restantes parâmetros idênticos ao EXP-027: long + short, EMA 9/21, stop `2 ATR`, alvo `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, sem trailing/time exit, cooldown `0`, sem pullback e sem espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover.
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
