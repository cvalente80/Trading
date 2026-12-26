# EXP-045 · Espaçamento mínimo de 2 velas entre entradas

**Decisão: rejeitar; não promover.**

O replay foi executado sobre os mesmos candles verificados do EXP-033, com as mesmas janelas, execução, fees, slippage e sizing. A candidata impôs `2` velas entre entradas na mesma direção; a referência manteve espaçamento `0`.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência espaçamento 0 | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata espaçamento 2 | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Agosto/2024 OOS | Referência espaçamento 0 | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata espaçamento 2 | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |

**Gate OOS:** falhou retorno líquido agregado positivo, expectancy média positiva e PF médio acima de `1`. O drawdown máximo de `3,18%` ficou dentro do limite de `4%`, mas a candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay foi executado pelo `Exp045`; os dados brutos estão em `results.csv`.
