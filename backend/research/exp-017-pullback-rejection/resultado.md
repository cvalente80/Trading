# EXP-017 · Rejeição na vela de pullback

**Decisão: rejeitar e não promover à aplicação operacional.** A hipótese exigia que a vela que toca a EMA fechasse no quartil favorável do próprio range antes da confirmação: quartil superior para long e inferior para short. A regra reduziu a frequência e os custos, mas não produziu lucro fora da amostra.

| Amostra | Estratégia | Operações | Retorno líquido médio | Expectativa (USDT/op.) | Profit factor | Drawdown médio reportado | Comissões (USDT) |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | EXP-013 | 83 | −0,18% | −1,97 | 0,622 | 0,58% | 153,10 |
| Walk-forward maio–julho/2024 | Rejeição | 69 | −0,21% | −2,61 | 0,538 | 0,60% | 128,28 |
| Agosto/2024 OOS | EXP-013 | 103 | −1,05% | −3,06 | 0,479 | 1,51% | 162,66 |
| Agosto/2024 OOS | Rejeição | 97 | −1,00% | −3,08 | 0,481 | 1,44% | 158,68 |

O OOS melhorou apenas marginalmente o retorno médio, de −1,05% para −1,00%, e continuou com expectancy negativa e profit factor abaixo de 1. No walk-forward, a candidata piorou retorno e profit factor. A redução de 6 operações e cerca de 2,4 USDT de comissões no OOS não compensa a ausência de edge positivo.

O replay usou pullback DAY, confirmação de uma vela, intervalo mínimo de 96 velas por ativo/direção, objetivo mínimo de 2× os custos, stop de 2,5 ATR, objetivo de 2 ATR, risco de 0,25%, fee de 0,10% e slippage de 0,05%. As nove células walk-forward e as três células OOS foram executadas em pares BTCUSDT, ETHUSDT e SOLUSDT, com a mesma série e o mesmo motor para referência e candidata.

Conclusão: nenhuma alteração operacional foi promovida. A aplicação continua sem autorização para capital real, e a referência EXP-013 também permanece reprovada.
