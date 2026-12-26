# EXP-042 · Espaçamento mínimo de 12 velas entre entradas

**Decisão: rejeitar; não promover.**

O replay foi executado sobre os mesmos candles verificados do EXP-033, com as mesmas janelas, execução, fees, slippage e sizing. A candidata impôs `12` velas entre entradas na mesma direção; a referência manteve espaçamento `0`.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência espaçamento 0 | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata espaçamento 12 | 106 | −6,71% | −6,65 | 0,353 | 1,91% | 289,86 | 289.859,74 |
| Agosto/2024 OOS | Referência espaçamento 0 | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata espaçamento 12 | 132 | −3,88% | −2,87 | 0,603 | 2,91% | 334,10 | 334.097,61 |

**Gate OOS:** falhou retorno líquido agregado positivo, expectancy média positiva e PF médio acima de `1`. O drawdown máximo de `2,91%` ficou dentro do limite de `4%`, mas a candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay foi executado pelo `Exp042`; os dados brutos estão em `results.csv`.
