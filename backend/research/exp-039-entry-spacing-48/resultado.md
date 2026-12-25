# EXP-039 · Espaçamento mínimo de 48 velas entre entradas

**Decisão: rejeitar; não promover.**

O replay foi executado sobre os mesmos candles verificados do EXP-033, com as mesmas janelas, execução, fees, slippage e sizing. A candidata impôs `48` velas entre entradas na mesma direção; a referência manteve espaçamento `0`.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência espaçamento 0 | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata espaçamento 48 | 76 | −5,25% | −7,18 | 0,363 | 1,54% | 214,50 | 214.500,39 |
| Agosto/2024 OOS | Referência espaçamento 0 | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata espaçamento 48 | 91 | −3,14% | −3,39 | 0,555 | 2,35% | 228,62 | 228.615,66 |

Detalhe OOS da candidata:

| Par | Trades | Retorno líquido | Expectancy | Profit factor | Drawdown máx. | Fees | Turnover |
|---|---:|---:|---:|---:|---:|---:|---:|
| BTCUSDT | 31 | −1,36% | −4,38 | 0,435 | 2,35% | 88,97 | 88.973,00 |
| ETHUSDT | 29 | −0,54% | −1,86 | 0,741 | 1,49% | 80,77 | 80.771,40 |
| SOLUSDT | 31 | −1,24% | −3,93 | 0,490 | 2,14% | 58,87 | 58.871,25 |

**Gate OOS:** falhou retorno líquido agregado positivo, expectancy média positiva e PF médio acima de `1`. O drawdown máximo de `2,35%` ficou dentro do limite de `4%`, mas a candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay foi executado pelo `Exp039`; os dados brutos estão em `results.csv`.
