# EXP-010 · Validação da entrada por pullback

**Decisão: rejeitar a passagem a paper trading.** O retorno líquido foi negativo nos três ativos em todas as janelas de avaliação e no mês reservado de maio de 2026. O profit factor agregado ficou abaixo de 1 nas duas avaliações.

As simulações usaram os parâmetros do [protocolo congelado](protocol.json), velas de 15 minutos e 10 000 USDT por ativo e período, divididos igualmente entre long e short simulado. A referência por cruzamento de EMA usou os mesmos parâmetros e períodos. Só as partições fora da amostra entram nos cálculos.

| Amostra | Entrada | Retorno médio líquido | Comprar e manter (bruto) | Profit factor | Operações | Resultado líquido por operação (USDT) | Comissões totais (USDT) | Maior drawdown individual | Sharpe individual (intervalo) |
|---|---|---:|---:|---:|---:|---:|---:|---:|---|
| Walk-forward | pullback | -1.14% | -3.11% | 0.481 | 357 | -2.86 | 883.53 | 3.42% | -4.51 a -0.26 |
| Walk-forward | crossover | -0.54% | -3.11% | 0.326 | 112 | -4.31 | 316.93 | 1.71% | -2.87 a -0.58 |
| Maio | pullback | -5.34% | -5.30% | 0.313 | 409 | -3.92 | 1200.41 | 7.39% | -6.51 a -4.33 |
| Maio | crossover | -2.18% | -5.30% | 0.253 | 141 | -4.63 | 432.93 | 2.73% | -4.52 a -3.44 |

O retorno dá o mesmo peso a cada combinação de ativo e janela. O profit factor divide a soma dos ganhos líquidos pela soma absoluta das perdas líquidas das operações fechadas. O drawdown e o Sharpe são calculados por ativo e janela. O Sharpe do motor usa a duração de cada amostra, sem anualização.

| Amostra | Par | Retorno líquido em cada janela, por ordem | Média |
|---|---|---|---:|
| Walk-forward | BTCUSDT | -0.77%, -1.31%, -2.19% | -1.42% |
| Walk-forward | ETHUSDT | -1.14%, -0.50%, -1.87% | -1.17% |
| Walk-forward | SOLUSDT | -0.16%, -0.80%, -1.56% | -0.84% |
| Maio | BTCUSDT | -6.30% | -6.30% |
| Maio | ETHUSDT | -5.69% | -5.69% |
| Maio | SOLUSDT | -4.04% | -4.04% |

A média dos três pares por janela foi -0.69%, -0.87% e -1.88%. O protocolo exigia pelo menos duas janelas positivas, média positiva por par e ganhos nos três pares em maio. Em maio, o maior drawdown individual também ultrapassou a referência de 4%.

As quatro respostas originais da API estão arquivadas nesta pasta nos ficheiros JSON comprimidos.
