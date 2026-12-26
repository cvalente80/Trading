# EXP-041 · Espaçamento mínimo de 24 velas entre entradas

**Decisão: rejeitar; não promover.**

O replay foi executado sobre os mesmos candles verificados do EXP-033, com as mesmas janelas, execução, fees, slippage e sizing. A candidata impôs `24` velas entre entradas na mesma direção; a referência manteve espaçamento `0`.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência espaçamento 0 | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata espaçamento 24 | 92 | −6,30% | −7,28 | 0,335 | 1,80% | 258,90 | 258.895,03 |
| Agosto/2024 OOS | Referência espaçamento 0 | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata espaçamento 24 | 117 | −2,90% | −2,43 | 0,657 | 2,59% | 295,40 | 295.403,78 |

Detalhe OOS da candidata:

| Par | Trades | Retorno líquido | Expectancy | Profit factor | Drawdown máx. | Fees | Turnover |
|---|---:|---:|---:|---:|---:|---:|---:|
| BTCUSDT | 40 | −1,14% | −2,84 | 0,576 | 1,96% | 115,66 | 115.661,02 |
| ETHUSDT | 34 | −0,67% | −1,96 | 0,730 | 1,55% | 96,52 | 96.516,94 |
| SOLUSDT | 43 | −1,09% | −2,50 | 0,665 | 2,59% | 83,23 | 83.225,83 |

**Gate OOS:** falhou retorno líquido agregado positivo, expectancy média positiva e PF médio acima de `1`. O drawdown máximo de `2,59%` ficou dentro do limite de `4%`, mas a candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay foi executado pelo `Exp041`; os dados brutos estão em `results.csv`.
