# EXP-026 — Saída temporal máxima

## Hipótese

Fechar posições que permanecem abertas por 24h ou 48h pode evitar capital preso e saídas tardias. A referência mantém a duração máxima configurada em `0` (sem limite adicional).

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidatas: saída após `96` candles (24h) e `192` candles (48h); referência `0`.
- Restantes parâmetros idênticos ao EXP-025: long + short, EMA 9/21, stop `2 ATR`, alvo `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, cooldown `0`, sem pullback e sem espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover.
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
