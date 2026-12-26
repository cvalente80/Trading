# EXP-053 · Short-only sem saída por cruzamento

**Decisão de investigação: passou o gate OOS; recomendada para revisão antes de qualquer promoção operacional.**

O replay manteve os mesmos candles, períodos, execução, sizing, fees e slippage do EXP-052. A referência foi long+short sem saída por cruzamento; a candidata manteve essa regra e desativou apenas as entradas long.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência long+short | 100 | −6,89% | −5,52 | 0,431 | 1,65% | 273,26 | 273.264,90 |
| Walk-forward maio–julho/2024 | Candidata short-only | 54 | −1,98% | −4,10 | 0,632 | 1,65% | 146,78 | 146.777,06 |
| Agosto/2024 OOS | Referência long+short | 116 | −1,15% | −1,16 | 0,882 | 2,45% | 278,50 | 278.495,73 |
| Agosto/2024 OOS | Candidata short-only | 66 | **+0,86%** | **+1,01** | **1,207** | 2,45% | 160,17 | 160.171,63 |

**Gate OOS:** passou os quatro critérios: retorno líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`. A candidata foi melhor que a referência nos indicadores OOS, mas a configuração operacional não foi alterada automaticamente; a promoção requer revisão da robustez e confirmação de que o resultado não depende de uma única janela ou de amostra insuficiente.

O replay foi executado pelo `Exp053`; os dados brutos estão em `results.csv`.
