# EXP-047 · Filtro de alvo mínimo a 5× o custo

**Decisão: rejeitar; não promover.**

O replay foi executado sobre os mesmos candles verificados do EXP-033, com as mesmas janelas, execução, fees, slippage e sizing. A candidata exigiu `minTargetCostMultiple = 5,0`; a referência manteve `2,0`.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência 2× | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata 5× | 55 | −3,27% | −4,83 | 0,203 | 1,58% | 99,46 | 99.458,39 |
| Agosto/2024 OOS | Referência 2× | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata 5× | 85 | −1,46% | −1,02 | 0,917 | 2,58% | 154,08 | 154.082,42 |

**Gate OOS:** falhou retorno líquido agregado positivo, expectancy média positiva e PF médio acima de `1`. O drawdown máximo de `2,58%` ficou dentro do limite de `4%`, mas a candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay foi executado pelo `Exp047`; os dados brutos estão em `results.csv`.
