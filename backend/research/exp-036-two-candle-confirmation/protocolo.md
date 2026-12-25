# EXP-036 — Confirmação de entrada por duas velas

## Hipótese

Exigir duas velas de confirmação após o cruzamento EMA 9/21 pode eliminar cruzamentos que perdem força imediatamente, melhorando a qualidade das entradas sem alterar a geometria de risco.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidata: `entryConfirmationCandles = 2`; referência: `entryConfirmationCandles = 0`.
- Restantes parâmetros idênticos ao EXP-035/EXP-033: long + short, EMA 9/21, stop `2 ATR`, alvo `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, filtro RSI desativado, sem trailing/time exit, cooldown `0`, sem pullback e sem espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover (notional executado estimado por `fees / fee`).
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
