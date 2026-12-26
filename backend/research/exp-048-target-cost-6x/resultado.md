# EXP-048 · Filtro de alvo mínimo a 6× o custo

**Decisão: rejeitar; não promover.**

O replay foi executado sobre os mesmos candles verificados do EXP-033, com as mesmas janelas, execução, fees, slippage e sizing. A candidata exigiu `minTargetCostMultiple = 6,0`; a referência manteve `2,0`.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência 2× | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata 6× | 45 | −2,08% | −3,88 | 0,283 | 1,32% | 76,09 | 76.086,22 |
| Agosto/2024 OOS | Referência 2× | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata 6× | 68 | −0,50% | +0,99 | 1,602 | 2,49% | 113,38 | 113.384,28 |

**Gate OOS:** falhou o requisito de retorno líquido agregado positivo. Expectancy, profit factor e drawdown passaram, mas a candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay foi executado pelo `Exp048`; os dados brutos estão em `results.csv`.
