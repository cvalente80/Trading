# EXP-018 · Pullback superficial limitado a 0,5 ATR

**Decisão: rejeitar e não promover.** A entrada exigiu que a máxima/profundidade da vela que toca a EMA não excedesse 0,5 ATR da EMA rápida. A hipótese reduziu ligeiramente as perdas no OOS, mas não alcançou lucro positivo.

| Amostra | Estratégia | Operações | Retorno líquido médio | Expectativa (USDT/op.) | Profit factor | Drawdown médio | Comissões |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | EXP-013 | 83 | −0,18% | −1,97 | 0,622 | 0,58% | 153,10 |
| Walk-forward maio–julho/2024 | Pullback superficial | 81 | −0,18% | −2,05 | 0,596 | 0,62% | 151,03 |
| Agosto/2024 OOS | EXP-013 | 103 | −1,05% | −3,06 | 0,479 | 1,51% | 162,66 |
| Agosto/2024 OOS | Pullback superficial | 99 | −0,90% | −2,71 | 0,524 | 1,37% | 160,36 |

Embora o OOS tenha melhorado de −1,05% para −0,90%, a expectancy continuou negativa e o profit factor ficou abaixo de 1. No walk-forward, a candidata não melhorou o retorno e piorou expectancy e profit factor. Não há evidência suficiente para implementação operacional.

O protocolo manteve pullback DAY, confirmação de uma vela, intervalo mínimo de 96 velas por ativo/direção, objetivo mínimo de 2× os custos, stop de 2,5 ATR, objetivo de 2 ATR, risco de 0,25%, fee de 0,10% e slippage de 0,05%, nas mesmas séries BTCUSDT, ETHUSDT e SOLUSDT.
