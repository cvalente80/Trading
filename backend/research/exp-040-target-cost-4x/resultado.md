# EXP-040 · Filtro de alvo mínimo a 4× o custo

**Decisão: rejeitar; não promover.**

O replay foi executado sobre os mesmos candles verificados do EXP-033, com as mesmas janelas, execução, fees, slippage e sizing. A candidata exigiu `minTargetCostMultiple = 4,0`; a referência manteve `2,0`.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência 2× | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata 4× | 72 | −3,64% | −2,55 | infinito* | 1,58% | 147,45 | 147.447,93 |
| Agosto/2024 OOS | Referência 2× | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata 4× | 118 | −1,82% | −1,35 | 0,874 | 3,18% | 246,53 | 246.534,77 |

\* O PF médio do walk-forward é infinito porque as células com operações não tiveram perdas; isso não implica aprovação, pois o retorno e a expectancy foram negativos.

Detalhe OOS da candidata:

| Par | Trades | Retorno líquido | Expectancy | Profit factor | Drawdown máx. | Fees | Turnover |
|---|---:|---:|---:|---:|---:|---:|---:|
| BTCUSDT | 28 | −1,43% | −5,11 | 0,301 | 2,35% | 62,90 | 62.896,48 |
| ETHUSDT | 30 | +1,01% | +3,36 | 1,654 | 0,74% | 70,59 | 70.590,78 |
| SOLUSDT | 60 | −1,40% | −2,30 | 0,666 | 3,18% | 113,05 | 113.047,51 |

**Gate OOS:** falhou retorno líquido agregado positivo, expectancy média positiva e PF médio acima de `1`. O drawdown máximo de `3,18%` ficou dentro do limite de `4%`, mas a candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay foi executado pelo `Exp040`; os dados brutos estão em `results.csv`.
