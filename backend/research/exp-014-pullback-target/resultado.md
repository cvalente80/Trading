# EXP-014 · Objetivo de saída de 3 ATR

**Decisão: manter o objetivo de 2 ATR do EXP-013 como referência de investigação.** A alteração para 3 ATR aumentou o ganho médio nas operações vencedoras e reduziu a frequência de vitórias nas duas amostras. A perda média por operação diminuiu em abril, mas aumentou no walk-forward. A hipótese exigia melhoria nas duas avaliações.

| Amostra | Estratégia | Operações | Resultado líquido por operação (USDT) | Profit factor | Retorno líquido médio | Comissões (USDT) | Pior drawdown por direção |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward | EXP-013 | 79 | -1,98 | 0,63 | -0,16% | 132,81 | 0,85% |
| Walk-forward | Objetivo 3 ATR | 78 | -2,09 | 0,66 | -0,17% | 131,83 | 0,97% |
| Abril OOS | EXP-013 | 97 | -2,04 | 0,60 | -0,66% | 157,65 | 1,41% |
| Abril OOS | Objetivo 3 ATR | 97 | -1,56 | 0,72 | -0,50% | 157,76 | 1,31% |

| Amostra | Par | Operações com 3 ATR | Resultado por operação EXP-013 → com 3 ATR (USDT) | Retorno EXP-013 → com 3 ATR |
|---|---|---:|---:|---:|
| Walk-forward | BTCUSDT | 18 | 0,27 → -0,68 | 0,02% → -0,03% |
| Walk-forward | ETHUSDT | 28 | -2,61 → -1,49 | -0,24% → -0,14% |
| Walk-forward | SOLUSDT | 32 | -2,76 → -3,42 | -0,27% → -0,34% |
| Abril OOS | BTCUSDT | 25 | -3,39 → -1,94 | -0,85% → -0,49% |
| Abril OOS | ETHUSDT | 36 | -2,51 → -1,78 | -0,90% → -0,64% |
| Abril OOS | SOLUSDT | 36 | -0,63 → -1,07 | -0,23% → -0,38% |

| Amostra | Objetivo | Saídas no objetivo | Operações vencedoras | Ganho médio das vencedoras (USDT) |
|---|---|---:|---:|---:|
| Walk-forward | EXP-013 | 38/79 | 38/79 (48,10%) | 7,10 |
| Walk-forward | Objetivo 3 ATR | 27/78 | 29/78 (37,18%) | 10,78 |
| Abril OOS | EXP-013 | 43/97 | 44/97 (45,36%) | 6,88 |
| Abril OOS | Objetivo 3 ATR | 34/97 | 37/97 (38,14%) | 10,45 |

No OOS, as duas variantes fecharam 97 operações e pagaram praticamente as mesmas comissões. Com 3 ATR, o ganho médio das vencedoras subiu 3,57 USDT enquanto o número de vitórias caiu de 44 para 37. O saldo líquido por operação melhorou em BTC e ETH e piorou em SOL. O ETH foi o único ativo em que esta métrica melhorou nas duas amostras. No walk-forward, a média do retorno dos três ativos com 3 ATR foi −0,18% em janeiro, +0,03% em fevereiro e −0,36% em março. A contagem de operações e o drawdown cumpriram os limites. A expectativa negativa e o profit factor abaixo de 1 em ambas as amostras impedem a promoção a paper trading.

## Implementação e verificação

No motor long e short, o parâmetro de investigação `extraExitTargetAtr=1` acrescenta 1 ATR ao objetivo de lucro relativamente ao preço de entrada. O filtro de custos usa `targetAtr=2` e `minTargetCostMultiple=2`. O valor padrão de `extraExitTargetAtr` é zero. As duas variantes usaram `pullbackEntry=true`, `minEntrySpacingCandles=96`, `volumeFilter=false`, `conservative=false`, `enableShort=true`, `riskPercent=0.25` e os restantes parâmetros do protocolo.

As 12 séries mensais somam 34 560 velas de 15 minutos. O ensaio verificou checksums, continuidade, datas sobrepostas entre as variantes, distância do objetivo em relação à entrada, filtro mínimo de custos e espaçamento das operações fechadas por direção. A comparação reproduz o tratamento de stops, objetivos, cruzamentos e posições abertas do EXP-013. Os shorts são simulados com dados spot. O drawdown é o pior observado entre as direções de um ativo. O retorno médio dá peso igual a cada célula e a expectativa dá peso igual a cada operação fechada. As janelas são históricas e os parâmetros foram fixados antes da aquisição das velas.

O backend passou os 74 testes Maven. A repetição separada do EXP-013 nos dados originais de maio a agosto de 2025 produziu um CSV idêntico ao arquivado. [Protocolo](protocolo.md) · [Resultados por partição](cells.csv) · [Checksums dos arquivos](SHA256SUMS)

Para repetir, guardar os ZIP mensais e os respetivos ficheiros de checksum na mesma pasta. O caminho no arquivo público é `data/spot/monthly/klines/{symbol}/15m/{symbol}-15m-{YYYY-MM}.zip`. A partir da raiz do projeto, usar JDK 25 e Maven. [Binance Public Data](https://data.binance.vision/)

```sh
mvn -q -f backend/pom.xml compile dependency:build-classpath -Dmdep.outputFile=target/exp014-classpath.txt
cp_exp="backend/target/classes:$(cat backend/target/exp014-classpath.txt)"
classes_exp="$(mktemp -d)"
javac -cp "$cp_exp" -d "$classes_exp" backend/research/exp-011-pullback-24h/Exp011.java backend/research/exp-014-pullback-target/Exp014.java
java -Xmx1g -cp "$classes_exp:$cp_exp" Exp014 /caminho/dos/dados
```
