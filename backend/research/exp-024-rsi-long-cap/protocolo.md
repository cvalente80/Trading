# EXP-024 — Limite superior de RSI para entradas long

## Hipótese

Evitar entradas long com RSI elevado pode reduzir compras tardias e melhorar a qualidade das entradas. Serão comparados limites máximos de RSI `35` e `40` contra a referência `45`.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidatas: RSI máximo long `35` e `40`; referência `45`.
- Restantes parâmetros idênticos ao EXP-023: long + short, EMA 9/21, stop `2 ATR`, alvo `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, cooldown `0`, sem pullback e sem espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover.
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
