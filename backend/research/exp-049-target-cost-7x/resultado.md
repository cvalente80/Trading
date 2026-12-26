# EXP-049 · Filtro de alvo mínimo a 7× o custo

**Decisão: rejeitar; não promover.**

O replay foi executado sobre os mesmos candles verificados do EXP-033, com as mesmas janelas, execução, fees, slippage e sizing. A candidata exigiu `minTargetCostMultiple = 7,0`; a referência manteve `2,0`.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência 2× | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata 7× | 28 | −1,94% | −5,03 | 0,189 | 1,19% | 41,23 | 41.226,55 |
| Agosto/2024 OOS | Referência 2× | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata 7× | 48 | −0,32% | +0,66 | 1,281 | 1,76% | 71,52 | 71.519,37 |

**Gate OOS:** falhou o requisito de retorno líquido agregado positivo. Expectancy, profit factor e drawdown passaram, mas a candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay foi executado pelo `Exp049`; os dados brutos estão em `results.csv`.
