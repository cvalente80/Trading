# EXP-037 · Confirmação de entrada por três velas

**Decisão: rejeitar; não promover.**

O replay foi executado sobre os mesmos candles verificados do EXP-033, com as mesmas janelas, execução, fees, slippage e sizing. A candidata exigiu três velas de confirmação após o cruzamento EMA 9/21; a referência manteve confirmação `0`.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência confirmação 0 | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata confirmação 3 | 92 | −5,37% | −5,63 | 0,368 | 1,79% | 241,07 | 241.071,86 |
| Agosto/2024 OOS | Referência confirmação 0 | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata confirmação 3 | 122 | −0,74% | −0,56 | 0,918 | 2,51% | 287,91 | 287.913,32 |

Detalhe OOS da candidata:

| Par | Trades | Retorno líquido | Expectancy | Profit factor | Drawdown máx. | Fees | Turnover |
|---|---:|---:|---:|---:|---:|---:|---:|
| BTCUSDT | 41 | −0,83% | −2,02 | 0,697 | 1,84% | 112,21 | 112.214,21 |
| ETHUSDT | 37 | +0,18% | +0,50 | 1,080 | 1,14% | 96,02 | 96.021,73 |
| SOLUSDT | 44 | −0,10% | −0,15 | 0,977 | 2,51% | 79,68 | 79.677,39 |

**Gate OOS:** falhou retorno líquido agregado positivo, expectancy média positiva e PF médio acima de `1`. O drawdown máximo de `2,51%` ficou dentro do limite de `4%`, mas a candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay foi executado pelo `Exp037`; os dados brutos estão em `results.csv`.
