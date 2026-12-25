# EXP-027 — Trailing stop baseado em ATR

## Hipótese

Um trailing stop de `1,0` ou `1,5 ATR` pode proteger ganhos e reduzir perdas após movimentos favoráveis. A referência mantém o trailing stop desativado (`0`).

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidatas: trailing stop `1,0 ATR` e `1,5 ATR`; referência `0`.
- Restantes parâmetros idênticos ao EXP-026: long + short, EMA 9/21, stop inicial `2 ATR`, alvo `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, sem saída temporal, cooldown `0`, sem pullback e sem espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover.
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
