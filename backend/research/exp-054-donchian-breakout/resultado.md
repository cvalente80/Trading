# EXP-054 · Breakout Donchian com saída estrutural

**Decisão: rejeitar; não promover.**

O replay foi executado exatamente sobre o protocolo congelado. A candidata usou Donchian de 20 candles, ATR(14), stop `2 ATR`, alvo `4 ATR`, sem saída por cruzamento EMA. A referência manteve o baseline EMA 9/21.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência EMA | 142 | −12,53% | −5,54 | 0,401 | 3,18% | 399,04 | 399.038,57 |
| Walk-forward maio–julho/2024 | Candidata Donchian | 293 | −13,76% | −2,75 | 0,695 | 5,22% | 819,18 | 819.183,77 |
| Agosto/2024 OOS | Referência EMA | 163 | −3,76% | −2,27 | 0,679 | 3,18% | 411,23 | 411.234,10 |
| Agosto/2024 OOS | Candidata Donchian | 338 | −3,95% | −1,28 | 0,864 | 5,96% | 763,02 | 763.016,56 |

**Gate OOS:** falhou retorno líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown até `4%`. A candidata foi rejeitada e a configuração operacional permanece inalterada.

O replay foi executado pelo `Exp054`; os dados brutos estão em `results.csv`.
