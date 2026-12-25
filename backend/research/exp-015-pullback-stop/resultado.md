# EXP-015 · Encurtar o stop inicial para 1,5 ATR

**Decisão: rejeitar o stop de 1,5 ATR e manter o de 2,5 ATR como referência de investigação.** A perda líquida média por operação aumentou nos três pares e em ambas as amostras. As duas variantes fecharam o mesmo número de operações em cada amostra. Em dezembro, as saídas por stop passaram de 24 para 52 em 103 operações, enquanto as saídas no objetivo caíram de 49 para 42. A posição maior aumentou o ganho médio das operações vencedoras e também o custo de negociar: as comissões totais de dezembro passaram de 178,11 para 266,97 USDT.

| Amostra | Estratégia | Operações | Resultado líquido por operação (USDT) | Profit factor | Retorno líquido médio | Comissões (USDT) | Pior drawdown por direção |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward | EXP-013 | 83 | -3,18 | 0,45 | -0,29% | 158,11 | 1,00% |
| Walk-forward | Stop de 1,5 ATR | 83 | -4,31 | 0,44 | -0,40% | 235,09 | 1,47% |
| Dezembro OOS | EXP-013 | 103 | -1,98 | 0,62 | -0,69% | 178,11 | 2,00% |
| Dezembro OOS | Stop de 1,5 ATR | 103 | -2,98 | 0,58 | -1,03% | 266,97 | 2,10% |

| Amostra | Par | Operações com stop de 1,5 ATR | Resultado por operação EXP-013 → com stop de 1,5 ATR (USDT) | Retorno EXP-013 → com stop de 1,5 ATR |
|---|---|---:|---:|---:|
| Walk-forward | BTCUSDT | 23 | -0,99 → -1,16 | -0,08% → -0,09% |
| Walk-forward | ETHUSDT | 26 | -1,86 → -3,64 | -0,16% → -0,32% |
| Walk-forward | SOLUSDT | 34 | -5,68 → -6,96 | -0,64% → -0,79% |
| Dezembro OOS | BTCUSDT | 33 | -1,63 → -1,85 | -0,54% → -0,61% |
| Dezembro OOS | ETHUSDT | 34 | -1,35 → -3,09 | -0,47% → -1,07% |
| Dezembro OOS | SOLUSDT | 36 | -2,90 → -3,91 | -1,04% → -1,41% |

| Amostra | Stop | Saídas por stop | Saídas no objetivo | Operações vencedoras | Ganho médio das vencedoras (USDT) | Comissões por operação fechada¹ (USDT) |
|---|---|---:|---:|---:|---:|---:|
| Walk-forward | EXP-013 | 25/83 (30,12%) | 35/83 | 35/83 (42,17%) | 6,20 | 1,90 |
| Walk-forward | Stop de 1,5 ATR | 47/83 (56,63%) | 30/83 | 30/83 (36,14%) | 9,43 | 2,83 |
| Dezembro OOS | EXP-013 | 24/103 (23,30%) | 49/103 | 49/103 (47,57%) | 6,67 | 1,73 |
| Dezembro OOS | Stop de 1,5 ATR | 52/103 (50,49%) | 42/103 | 42/103 (40,78%) | 10,09 | 2,59 |

¹ Comissões totais reportadas pelo motor divididas pelo número de operações fechadas. O motor pode incluir comissões associadas a posições ainda abertas no fim da partição.

Com o stop de 1,5 ATR, a média do retorno dos três ativos nas janelas de setembro, outubro e novembro foi −0,56%, −0,21% e −0,42%, respetivamente. A candidata cumpriu os limites de amostra e de drawdown, mas falhou o critério principal, a rentabilidade e a consistência exigidas para paper trading.

## Implementação e verificação

O [ensaio EXP-015](Exp015.java) usa o parâmetro nativo `stopAtr` do backtester e das rotas walk-forward: 2,5 na referência e 1,5 na candidata. O stop também intervém no cálculo da quantidade, com orçamento de risco de 0,25% por operação em cada direção e limite de capital. Os resultados medem o efeito conjunto da distância e do dimensionamento previsto pela estratégia. Os shorts são simulados com dados spot. O motor long verifica o stop na vela de entrada e trata gaps adversos à abertura. O motor short começa a verificar o stop na vela seguinte e modela a saída no nível do stop acrescido de slippage. Esta assimetria de execução do EXP-013 aplica-se às duas variantes.

As duas simulações usaram os mesmos 12 arquivos públicos da Binance, com checksum e continuidade verificados, num total de 35 136 velas. O leitor usa milissegundos para os arquivos de 2024 e microssegundos a partir de janeiro de 2025. O ensaio recalculou o ATR a partir das 14 velas fechadas antes de cada operação fechada para verificar o preço do stop, o objetivo e o filtro de custos. Verificou também o intervalo mínimo por direção e o mesmo período e benchmark em cada comparação. A repetição separada do EXP-013 nas velas originais produziu um CSV idêntico ao arquivado.

O retorno médio atribui peso igual a cada célula e inclui posições abertas marcadas no fim do período. A expectativa e o profit factor agregam operações fechadas. O drawdown é o pior observado entre as direções individuais. [Protocolo](protocolo.md) · [Dados por par e janela](cells.csv) · [Manifesto dos arquivos](SHA256SUMS)

Para repetir, colocar na mesma pasta os ZIP mensais e os respetivos checksums. Usar JDK 25 e Maven a partir da raiz do projeto. Os arquivos estão em `data/spot/monthly/klines/{symbol}/15m/{symbol}-15m-{YYYY-MM}.zip`. [Binance Public Data](https://data.binance.vision/)

```sh
mvn -q -f backend/pom.xml compile dependency:build-classpath -Dmdep.outputFile=target/exp015-classpath.txt
cp_exp="backend/target/classes:$(cat backend/target/exp015-classpath.txt)"
classes_exp="$(mktemp -d)"
javac -cp "$cp_exp" -d "$classes_exp" backend/research/exp-011-pullback-24h/Exp011.java backend/research/exp-015-pullback-stop/Exp015.java
java -Xmx1g -cp "$classes_exp:$cp_exp" Exp015 /caminho/dos/dados
```
