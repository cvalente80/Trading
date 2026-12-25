# EXP-023 — Cooldown após stop

## Hipótese

Impedir novas entradas durante 48 ou 96 candles após um stop pode reduzir a sequência de perdas e o turnover sem alterar os sinais. A referência usa cooldown `0`.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidatas: cooldown após stop de `48` e `96` candles; referência `0`.
- Restantes parâmetros idênticos ao EXP-021/022: long + short, EMA 9/21, stop `2 ATR`, alvo `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, sem pullback e sem espaçamento entre entradas.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover.
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
