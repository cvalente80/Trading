# EXP-035 · Banda RSI neutra ativa

**Decisão: rejeitar; não promover.**

O replay foi executado sobre os mesmos candles verificados do EXP-033, com as mesmas janelas, execução, fees, slippage e sizing. A candidata ativou RSI(14) com banda long `35–50` e short `50–65`; a referência manteve o filtro RSI desativado.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência sem RSI | 118 | −7,54% | −6,51 | 0,326 | 1,91% | 321,63 | 321.631,88 |
| Walk-forward maio–julho/2024 | Candidata RSI 35–50 / 50–65 | 24 | −1,13% | −3,27 | infinito* | 0,64% | 53,64 | 53.635,49 |
| Agosto/2024 OOS | Referência sem RSI | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata RSI 35–50 / 50–65 | 34 | −1,33% | −3,90 | 0,484 | 1,32% | 90,19 | 90.192,62 |

\* O PF médio do walk-forward é infinito porque as células com operações não tiveram perdas; isso não implica aprovação, pois o retorno e a expectancy foram negativos.

Detalhe OOS da candidata:

| Par | Trades | Retorno líquido | Expectancy | Profit factor | Drawdown máx. | Fees | Turnover |
|---|---:|---:|---:|---:|---:|---:|---:|
| BTCUSDT | 11 | −0,44% | −3,97 | 0,458 | 1,01% | 34,36 | 34.356,16 |
| ETHUSDT | 10 | −0,43% | −4,28 | 0,461 | 0,79% | 28,55 | 28.547,41 |
| SOLUSDT | 13 | −0,47% | −3,44 | 0,532 | 1,32% | 27,29 | 27.289,05 |

**Gate OOS:** falhou retorno líquido positivo, expectancy positiva e PF > 1. O drawdown máximo de 1,32% ficou dentro do limite de 4%, mas não compensa as restantes falhas. A configuração operacional permanece inalterada.

O replay foi executado pelo `Exp035`; os dados brutos estão em `results.csv`.
