# Validação temporal adicional — short-only sem cruzamento

Esta validação não altera a hipótese nem procura um novo conjunto de parâmetros. A variante do EXP-053 fica congelada: short-only, sem saída por cruzamento, stop `2 ATR`, target `4 ATR`, `minTargetCostMultiple = 2,0`, risco `0,25%`, fee `0,10%`, slippage `0,05%` e restantes filtros inalterados.

Cada mês de maio a agosto de 2024 é tratado como uma janela OOS independente/rolling, usando os mesmos candles verificados. A referência é long+short sem saída por cruzamento. O gate é o mesmo: retorno líquido positivo, expectancy positiva, PF acima de `1` e drawdown até `4%`.
