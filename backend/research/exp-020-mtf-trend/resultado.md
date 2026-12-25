# EXP-020 · Trend following multi-timeframe

**Decisão: rejeitar e não promover.** A candidata combinou cruzamento EMA 9/21 em 15 minutos com filtro de tendência de timeframe superior, stop de 2 ATR, alvo de 4 ATR, risco de 0,25% e filtro de alvo mínimo de 2× os custos.

| Amostra | Estratégia | Operações | Retorno líquido médio | Expectativa (USDT/op.) | Profit factor | Drawdown médio | Comissões |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência sem MTF | 315 | −1,55% | −4,45 | 0,446 | 2,21% | 828,81 |
| Walk-forward maio–julho/2024 | MTF | 118 | −0,84% | −6,36 | 0,296 | 1,30% | 321,63 |
| Agosto/2024 OOS | Referência sem MTF | 411 | −4,35% | −3,15 | 0,552 | 5,71% | 965,81 |
| Agosto/2024 OOS | MTF | 162 | −1,21% | −2,24 | 0,675 | 2,40% | 406,61 |

O filtro multi-timeframe reduziu muito a exposição, trades e drawdown, mas permaneceu negativo fora da amostra. Também piorou expectancy e profit factor no walk-forward. Como o OOS não foi positivo, a estratégia não foi implementada operacionalmente.
