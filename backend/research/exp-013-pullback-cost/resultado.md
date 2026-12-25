# EXP-013 · Objetivo mínimo face aos custos

**Decisão: manter em investigação.** Exigir um objetivo bruto de pelo menos duas vezes o custo estimado reduziu a perda líquida média por operação nas duas amostras. A melhoria agregada no walk-forward foi de apenas 0,02 USDT por operação e só o BTC melhorou individualmente. No OOS de agosto, a melhoria foi de 0,96 USDT por operação e ocorreu nos três pares. A expectativa permaneceu negativa, mesmo com as comissões totais de agosto a cair de 239,94 para 144,81 USDT.

| Amostra | Estratégia | Operações | Resultado líquido por operação (USDT) | Profit factor | Retorno líquido médio | Comissões (USDT) | Pior drawdown por direção |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward | EXP-011 | 96 | -2,99 | 0,46 | -0,33% | 237,01 | 1,16% |
| Walk-forward | Objetivo/custo ≥ 2 | 80 | -2,97 | 0,47 | -0,26% | 149,75 | 0,90% |
| Agosto OOS | EXP-011 | 104 | -3,27 | 0,43 | -1,13% | 239,94 | 1,95% |
| Agosto OOS | Objetivo/custo ≥ 2 | 84 | -2,31 | 0,56 | -0,65% | 144,81 | 1,50% |

| Amostra | Par | Operações com filtro | Resultado por operação EXP-011 → com filtro (USDT) | Retorno EXP-011 → com filtro |
|---|---|---:|---:|---:|
| Walk-forward | BTCUSDT | 18 | -4,48 → -4,03 | -0,50% → -0,24% |
| Walk-forward | ETHUSDT | 30 | -2,32 → -2,34 | -0,24% → -0,23% |
| Walk-forward | SOLUSDT | 32 | -2,18 → -2,96 | -0,24% → -0,32% |
| Agosto OOS | BTCUSDT | 16 | -4,87 → -3,04 | -1,75% → -0,49% |
| Agosto OOS | ETHUSDT | 36 | -3,65 → -3,46 | -1,31% → -1,25% |
| Agosto OOS | SOLUSDT | 32 | -1,04 → -0,66 | -0,33% → -0,21% |

As três janelas de teste da candidata tiveram retorno médio negativo: −0,22% em maio, −0,37% em junho e −0,21% em julho. A melhoria da expectativa satisfaz o critério comparativo fixado para as amostras observadas. O drawdown e o número de operações também passaram os limites fixados. A expectativa negativa, o profit factor abaixo de 1 e as perdas nos três ativos impedem a passagem a paper trading. A pequena diferença no walk-forward e a variação entre os ativos limitam a evidência de que o filtro melhora a seleção de forma consistente.

## Dados e reprodução

O ensaio aplicou o motor do EXP-011 às mesmas velas em ambas as variantes. Manteve 96 velas entre entradas por ativo e direção e deixou o filtro de volume desligado. Usou o ATR de 14 velas e o preço de fecho da vela de confirmação, conhecidos antes da entrada na abertura seguinte. Verificou a continuidade das 35 424 velas spot de 15 minutos, os checksums dos 12 arquivos públicos da Binance, o intervalo entre operações e o objetivo mínimo de todas as operações fechadas da candidata. Os shorts são simulados com dados spot. O drawdown apresentado é o pior observado entre as direções individuais.

A métrica principal divide o P&L líquido das operações fechadas pelo respetivo número. O retorno dá o mesmo peso a cada combinação de ativo e janela. O profit factor divide os ganhos líquidos das operações vencedoras pelas perdas absolutas das perdedoras. O OOS cobre o mês de agosto de 2025 completo. Os limiares e o período foram fixados antes da aquisição das velas.

O backend passou os 73 testes Maven. A repetição separada do EXP-011 nos meses originais produziu um CSV idêntico ao arquivado. [Protocolo](protocolo.md) · [Resultados por partição](cells.csv) · [Manifesto SHA-256](SHA256SUMS)

Para repetir, guardar os 12 ZIP mensais e os respetivos ficheiros de checksum na mesma pasta. O arquivo público segue o caminho `data/spot/monthly/klines/{symbol}/15m/{symbol}-15m-{YYYY-MM}.zip`. A partir da raiz do projeto, usar JDK 25 e Maven. [Binance Public Data](https://data.binance.vision/)

```sh
mvn -q -f backend/pom.xml compile dependency:build-classpath -Dmdep.outputFile=target/exp013-classpath.txt
cp_exp="backend/target/classes:$(cat backend/target/exp013-classpath.txt)"
classes_exp="$(mktemp -d)"
javac -cp "$cp_exp" -d "$classes_exp" backend/research/exp-011-pullback-24h/Exp011.java backend/research/exp-013-pullback-cost/Exp013.java
java -Xmx1g -cp "$classes_exp:$cp_exp" Exp013 /caminho/dos/dados
```

As rotas walk-forward aceitam `minTargetCostMultiple=2` para a candidata e `0` para a referência. Usar em ambas `pullbackEntry=true&minEntrySpacingCandles=96&volumeFilter=false&conservative=false&enableShort=true&riskPercent=0.25` e os restantes parâmetros do protocolo.
