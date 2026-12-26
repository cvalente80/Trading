# EXP-052 · Remoção da saída por cruzamento contrário

**Decisão: rejeitar; não promover.**

O replay manteve os mesmos candles, períodos, execução, sizing, fees, slippage e gate do EXP-051. A candidata desativou apenas as saídas por cruzamento contrário; a referência manteve o comportamento atual.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência | 118 | −7,54% | −5,43 | 0,415 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata | 100 | −6,89% | −5,52 | 0,431 | 1,65% | 273,26 | 273.264,90 |
| Agosto/2024 OOS | Referência | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata | 116 | −1,15% | −1,16 | 0,882 | 2,45% | 278,50 | 278.495,73 |

**Gate OOS:** falhou retorno líquido positivo, expectancy positiva e profit factor acima de `1`. O drawdown máximo de `2,45%` ficou dentro do limite de `4%`; ainda assim, a candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay foi executado pelo `Exp052`; os dados brutos estão em `results.csv`.
