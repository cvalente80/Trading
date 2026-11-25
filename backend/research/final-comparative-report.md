# Relatório comparativo final

Todos os resultados são simulações OOS nos pares BTCUSDT, ETHUSDT e SOLUSDT. O último protocolo usou 3 janelas de 3.000 candles, 50% treino, 20% validação e 30% OOS, com custos de 0,1% de fee e 0,05% de slippage.

| Configuração | Retorno OOS | DD máx. | Trades | Expectancy | PF | Sharpe | Sortino | Calmar | Exposição média | Exposição máx. |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Baseline: 0 / 2 / 4, long-only | -8,30% | 3,27% | 51 | -18,40 | 0,58 | -0,97 | -0,24 | -0,41 | 4,25% | 99,19% |
| Target 2, stop 2,5, confirmação 1, long-only | -9,07% | 4,00% | 38 | -18,17 | 0,21 | — | — | — | — | — |
| Target 3, stop 2,5, confirmação 1, long-only | -9,94% | 4,41% | 38 | -19,21 | 0,28 | — | — | — | — | — |
| Target 2, stop 2,5, confirmação 1, long+short | -8,42% | 4,00% | 87 | -9,06 | 0,36 | — | — | — | — | — |
| Conservadora target 2, long+short | -0,51% | 0,44% | 4 | -5,71 | 0,00 | — | — | — | — | — |
| OOS final target 2, stop 2,5, confirmação 1, long+short | **-7,11%** | **2,97%** | **107** | **-6,43** | 0,46 | -1,32 | -0,46 | -0,42 | **2,88%** | **50,10%** |

## Recomendação

A melhor configuração para continuar a investigação é o OOS final com target 2 ATR, stop 2,5 ATR, confirmação de 1 vela e long+short. É a melhor combinação de retorno relativo, drawdown, expectancy, número de trades e exposição máxima entre as configurações com amostra relevante.

Esta recomendação é relativa: o retorno continua negativo, o profit factor continua abaixo de 1 e Sharpe/Sortino continuam negativos. Portanto, nenhuma configuração está aprovada para capital real. A próxima etapa deve ser paper trading e validação num período futuro ainda não usado.
