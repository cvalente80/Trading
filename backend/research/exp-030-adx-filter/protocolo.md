# EXP-030 — Filtro de força de tendência por ADX

## Hipótese

Exigir ADX mínimo de `20` ou `25` pode eliminar sinais em regimes laterais e melhorar a qualidade das entradas. A referência mantém o filtro ADX desativado.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidatas: filtro ADX ativo com mínimo `20` e `25`; referência sem filtro.
- Restantes parâmetros idênticos ao EXP-029: long + short, EMA 9/21, stop `2 ATR`, alvo `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, sem trailing/time exit, cooldown `0`, sem pullback e sem espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover.
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
