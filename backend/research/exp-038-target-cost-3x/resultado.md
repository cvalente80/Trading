# EXP-038 · Filtro de alvo mínimo a 3× o custo

**Decisão: rejeitar; não promover.**

O replay foi executado sobre os mesmos candles verificados do EXP-033, com as mesmas janelas, execução, fees, slippage e sizing. A candidata exigiu `minTargetCostMultiple = 3,0`; a referência manteve `2,0`.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência 2× | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata 3× | 96 | −5,58% | −5,76 | 0,384 | 1,91% | 230,25 | 230.254,80 |
| Agosto/2024 OOS | Referência 2× | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata 3× | 142 | −2,14% | −1,39 | 0,798 | 3,18% | 325,97 | 325.970,55 |

Detalhe OOS da candidata:

| Par | Trades | Retorno líquido | Expectancy | Profit factor | Drawdown máx. | Fees | Turnover |
|---|---:|---:|---:|---:|---:|---:|---:|
| BTCUSDT | 41 | −1,31% | −3,20 | 0,518 | 2,03% | 106,41 | 106.405,74 |
| ETHUSDT | 40 | +0,42% | +1,04 | 1,173 | 1,23% | 103,06 | 103.061,42 |
| SOLUSDT | 61 | −1,25% | −2,01 | 0,703 | 3,18% | 116,50 | 116.503,40 |

**Gate OOS:** falhou retorno líquido agregado positivo, expectancy média positiva e PF médio acima de `1`. O drawdown máximo de `3,18%` ficou dentro do limite de `4%`, mas a candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay foi executado pelo `Exp038`; os dados brutos estão em `results.csv`.
