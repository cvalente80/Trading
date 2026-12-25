# EXP-033 — Filtro de regime de volatilidade

## Hipótese

Exigir que o ATR atual esteja acima de `0,75` ou `1,00` vezes a média dos ATR(14) dos 50 candles anteriores pode evitar sinais em compressão de volatilidade.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidatas: `ATR(14) / média ATR(14,50) >= 0,75` e `>= 1,00`; referência sem filtro.
- Restantes parâmetros idênticos ao EXP-032: long + short, EMA 9/21, stop `2 ATR`, alvo `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, sem trailing/time exit, cooldown `0`, sem pullback e sem espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover.
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
