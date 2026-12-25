# EXP-036 · Confirmação de entrada por duas velas

**Decisão: rejeitar; não promover.**

O replay foi executado sobre os mesmos candles verificados do EXP-033, com as mesmas janelas, execução, fees, slippage e sizing. A candidata exigiu duas velas de confirmação após o cruzamento EMA 9/21; a referência manteve confirmação `0`.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência confirmação 0 | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata confirmação 2 | 98 | −6,18% | −6,61 | 0,299 | 2,00% | 271,32 | 271.317,72 |
| Agosto/2024 OOS | Referência confirmação 0 | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata confirmação 2 | 133 | −2,44% | −1,84 | 0,730 | 2,36% | 323,96 | 323.959,92 |

Detalhe OOS da candidata:

| Par | Trades | Retorno líquido | Expectancy | Profit factor | Drawdown máx. | Fees | Turnover |
|---|---:|---:|---:|---:|---:|---:|---:|
| BTCUSDT | 46 | −1,30% | −2,83 | 0,570 | 2,30% | 131,00 | 130.995,38 |
| ETHUSDT | 39 | −0,85% | −2,17 | 0,705 | 1,56% | 102,33 | 102.325,24 |
| SOLUSDT | 48 | −0,29% | −0,52 | 0,915 | 2,36% | 90,64 | 90.639,30 |

**Gate OOS:** falhou retorno líquido positivo, expectancy positiva e PF > 1. O drawdown máximo de 2,36% ficou dentro do limite de 4%, mas não compensa as restantes falhas. A configuração operacional permanece inalterada.

O replay foi executado pelo `Exp036`; os dados brutos estão em `results.csv`.
