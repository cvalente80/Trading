# EXP-055 · Tendência em 1h a partir dos candles de 15m

**Decisão: rejeitar; não promover.**

O runner foi corrigido e reexecutado com a referência em 15m e a candidata nos candles 1h agregados deterministicamente. A candidata usou EMA 20/50, stop `2 ATR`, alvo `4 ATR` e sem saída por cruzamento.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média | PF médio | DD máx. | Fees |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência 15m | 481 | −25,03% | −3,86 | 0,543 | 6,19% | 1.863,82 |
| Walk-forward maio–julho/2024 | Candidata 1h | 30 | −0,35% | −1,25 | não robusto | 1,07% | 45,51 |
| Agosto/2024 OOS | Referência 15m | 163 | −3,76% | −2,27 | 0,679 | 3,18% | 411,23 |
| Agosto/2024 OOS | Candidata 1h | 10 | −0,95% | −10,07 | 0,172 | 1,07% | 12,70 |

**Gate OOS:** falhou retorno líquido positivo, expectancy positiva e profit factor acima de `1`. O drawdown ficou dentro de `4%`, mas a candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay corrigido foi executado pelo `Exp055`; os dados brutos estão em `results.csv`.
