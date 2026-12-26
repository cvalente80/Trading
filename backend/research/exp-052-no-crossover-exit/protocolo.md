# EXP-052 — Remoção da saída por cruzamento contrário

## Hipótese

A saída imediata por cruzamento contrário está a cristalizar perdas antes de os trades atingirem o target. A candidata ignora esse cruzamento depois da entrada e mantém a posição até stop, target ou fim do período.

## Protocolo congelado

- Referência: comportamento atual, com saídas `BEARISH_CROSS`/`BULLISH_CROSS`.
- Candidata: saída por cruzamento contrário desativada.
- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, agosto como holdout.
- Ambos: `minTargetCostMultiple = 2,0`, stop `2 ATR`, target `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, long+short, restantes filtros inalterados.
- Gate OOS: retorno líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown até `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
