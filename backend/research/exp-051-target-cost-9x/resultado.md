# EXP-051 · Filtro de alvo mínimo a 9× o custo

**Decisão: rejeitar; não promover.**

O replay foi executado sobre os mesmos candles verificados do EXP-050, com as mesmas janelas, execução, fees, slippage e sizing. A candidata exigiu `minTargetCostMultiple = 9,0`; a referência manteve `2,0`.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência 2× | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata 9× | 44 | −1,52% | −5,30 | 0,261 | 1,10% | 55,95 | 55.946,27 |
| Agosto/2024 OOS | Referência 2× | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata 9× | 28 | −0,33% | −2,75 | 0,843 | 1,10% | 36,20 | 36.199,36 |

**Gate OOS:** falhou retorno líquido positivo, expectancy positiva e profit factor acima de `1`. O drawdown máximo de `1,10%` ficou dentro do limite de `4%`, mas a candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay foi executado pelo `Exp051`; os dados brutos estão em `results.csv`.

Os testes Maven passaram com `mvn -q -Daether.syncContext.named.factory=rwlock-local -f backend/pom.xml test`.
