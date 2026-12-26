# EXP-053 — Short-only sem saída por cruzamento

## Hipótese

Após o EXP-052, que mostrou que os cruzamentos contrários destruíam desempenho mas não eram a única fonte de perda, testa-se a assimetria direcional. A candidata mantém a remoção da saída por cruzamento e desativa apenas as entradas long.

## Protocolo congelado

- Referência: long+short sem saída por cruzamento, comportamento do EXP-052.
- Candidata: short-only sem saída por cruzamento.
- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, agosto como holdout.
- Ambos: `minTargetCostMultiple = 2,0`, stop `2 ATR`, target `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, restantes filtros inalterados.
- Gate OOS: retorno líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown até `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
