# EXP-034 · Geometria 1,5 ATR / 3 ATR

**Decisão: rejeitar; não promover.**

Os candles foram recuperados de `/private/tmp/crypto-exp016-data.pUMXzB` e os 12 SHA-256 dos arquivos ZIP coincidiram com os `.CHECKSUM`. O replay usou as mesmas séries, janelas, execução, fees, slippage e sizing do EXP-033. A referência foi corrida lado a lado.

| Amostra | Variante | Trades | Retorno líquido | Expectancy média (USDT) | PF médio | Drawdown máx. | Fees | Turnover estimado |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência 2/4 ATR | 118 | −6,52% | −6,67 | 0,277 | 1,91% | 286,07 | 286.073,05 |
| Walk-forward maio–julho/2024 | Candidata 1,5/3 ATR | 104 | −6,44% | −5,81 | 0,383 | 1,81% | 323,91 | 323.909,39 |
| Agosto/2024 OOS | Referência 2/4 ATR | 162 | −3,64% | −2,22 | 0,683 | 3,18% | 406,61 | 406.605,96 |
| Agosto/2024 OOS | Candidata 1,5/3 ATR | 151 | −3,64% | −2,42 | 0,682 | 3,49% | 445,99 | 445.994,31 |

O agregado OOS por par da candidata foi:

| Par | Trades | Retorno líquido | Expectancy | Profit factor | Drawdown máx. | Fees | Turnover |
|---|---:|---:|---:|---:|---:|---:|---:|
| BTCUSDT | 45 | −1,99% | −4,42 | 0,426 | 2,77% | 149,10 | 149.104,86 |
| ETHUSDT | 45 | −0,31% | −0,69 | 0,899 | 1,52% | 150,00 | 149.999,26 |
| SOLUSDT | 61 | −1,34% | −2,15 | 0,720 | 3,49% | 146,89 | 146.890,19 |

**Gate OOS:** falhou retorno líquido positivo, expectancy positiva e PF > 1. O drawdown máximo individual de 3,49% ficou dentro do limite de 4%, mas isso não compensa as falhas restantes. A configuração operacional permanece inalterada.

O comando Maven obrigatório terminou com sucesso:

`mvn -q -Daether.syncContext.named.factory=rwlock-local test`
