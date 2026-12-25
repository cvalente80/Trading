# EXP-032 — Confirmação pela inclinação da EMA rápida

## Hipótese

Exigir que a EMA rápida esteja inclinada na direção da operação nos quatro candles anteriores pode evitar cruzamentos em mercados laterais. A referência não impõe filtro de inclinação.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Comparação: referência sem filtro versus inclinação EMA 9 favorável em 4 candles.
- Restantes parâmetros idênticos ao EXP-031: long + short, EMA 9/21, stop `2 ATR`, alvo `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, sem trailing/time exit, cooldown `0`, sem pullback e sem espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover.
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
