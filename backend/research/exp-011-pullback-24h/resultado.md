# EXP-011 · Resultado do pullback com intervalo de 24 horas

**Decisão: rejeitar a passagem a paper trading.** Espaçar as entradas cumpriu o objetivo de redução de custos e melhorou o retorno face ao EXP-010 nas mesmas velas. A candidata continuou a perder nos três ativos, tanto na média das janelas walk-forward como no mês reservado.

| Amostra | Intervalo entre entradas por direção | Operações fechadas | Comissões (USDT) | Retorno líquido médio | Profit factor agregado | Resultado líquido por operação (USDT) | Pior drawdown de uma direção |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward | Sem mínimo | 367 | 864,50 | −1,20% | 0,47 | −2,93 | 2,90% |
| Walk-forward | 24 horas | 90 | 219,19 | −0,31% | 0,45 | −3,05 | 0,95% |
| Dezembro OOS | Sem mínimo | 434 | 1 042,80 | −5,64% | 0,35 | −3,88 | 7,50% |
| Dezembro OOS | 24 horas | 119 | 273,95 | −1,88% | 0,28 | −4,74 | 2,97% |

| Ativo | Retorno médio nas três janelas da candidata | Retorno em dezembro | Operações em dezembro |
|---|---:|---:|---:|
| BTCUSDT | −0,28% | −1,34% | 39 |
| ETHUSDT | −0,42% | −2,42% | 40 |
| SOLUSDT | −0,22% | −1,88% | 40 |

No walk-forward, as operações caíram 75,5% e as comissões 74,6%. Em dezembro, as reduções foram de 72,6% e 73,7%. A candidata passou os critérios de custo, melhoria face à referência, dimensão da amostra e drawdown. Falhou os de retorno positivo, profit factor e consistência. As três janelas tiveram retornos médios líquidos de −0,23%, −0,17% e −0,51%. Comprar e manter teve retorno bruto médio de +0,05% nas janelas e −1,44% em dezembro.

## Dados e reprodução

O estudo verificou o SHA-256 dos 12 arquivos mensais da Binance e a continuidade de 35 136 velas de 15 minutos. Os dados são spot e as posições short são simuladas. A métrica de drawdown do motor combinado corresponde ao maior drawdown entre as duas direções de um ativo. O retorno médio atribui o mesmo capital a cada célula e as comissões são somadas em USDT. O profit factor considera apenas operações fechadas.

O [protocolo](protocolo.md) fixa as datas e os critérios. O [CSV](cells.csv) inclui o intervalo UTC e os resultados das duas variantes para cada ativo e partição. O [manifesto](SHA256SUMS) identifica os arquivos de entrada. O histórico público segue o caminho `data/spot/monthly/klines/{symbol}/15m/{symbol}-15m-{YYYY-MM}.zip`, acompanhado de `.zip.CHECKSUM`. [Binance Public Data](https://data.binance.vision/)

Com os 12 ZIP e os respetivos ficheiros de checksum na mesma pasta, executar a partir da raiz do projeto com JDK 25 e Maven. Substituir o último argumento pela pasta dos dados.

```sh
mvn -q -f backend/pom.xml compile dependency:build-classpath -Dmdep.outputFile=target/exp011-classpath.txt
java -Xmx1g -cp "backend/target/classes:$(cat backend/target/exp011-classpath.txt)" backend/research/exp-011-pullback-24h/Exp011.java /caminho/dos/dados
```

A API de investigação aceita `pullbackEntry=true&minEntrySpacingCandles=96` nas rotas de backtest e walk-forward. O intervalo começa na vela da execução de entrada e é contado separadamente por ativo e direção. Os restantes parâmetros do EXP-011 constam do protocolo.
