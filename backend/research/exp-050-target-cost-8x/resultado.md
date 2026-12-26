# EXP-050 · Filtro de alvo mínimo a 8× o custo

**Decisão: rejeitar; não promover.**

O replay foi executado sobre os mesmos candles verificados do EXP-033, com as mesmas janelas, execução, fees, slippage e sizing. A candidata exigiu `minTargetCostMultiple = 8,0`; a referência manteve `2,0`.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência 2× | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata 8× | 22 | −1,73% | −5,88 | 0,089 | 0,95% | 30,03 | 30.031,00 |
| Agosto/2024 OOS | Referência 2× | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata 8× | 37 | −0,21% | −0,06 | 0,976 | 1,29% | 51,33 | 51.330,56 |

**Gate OOS:** falhou retorno líquido positivo, expectancy positiva e profit factor acima de `1`. O drawdown máximo de `1,29%` ficou dentro do limite de `4%`, mas a candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay foi executado pelo `Exp050`; os dados brutos estão em `results.csv`.
