# EXP-012 · Volume na confirmação do pullback

**Decisão: rejeitar o filtro de volume para paper trading.** A perda líquida média por operação aumentou e o profit factor caiu nas duas amostras. As comissões diminuíram cerca de 10% no walk-forward e 11% no OOS. Em janeiro, a candidata perdeu mais capital nos três ativos em conjunto, mesmo com menos operações.

| Amostra | Estratégia | Operações | Comissões (USDT) | Retorno líquido médio | Expectativa (USDT/operação) | Profit factor | Pior drawdown por direção |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward | EXP-011 | 90 | 219,19 | -0,31% | -3,05 | 0,447 | 0,95% |
| Walk-forward | Com volume | 81 | 197,04 | -0,29% | -3,25 | 0,427 | 1,13% |
| Janeiro OOS | EXP-011 | 92 | 282,20 | -0,86% | -2,80 | 0,441 | 2,17% |
| Janeiro OOS | Com volume | 81 | 251,01 | -1,01% | -3,74 | 0,343 | 2,07% |

| Amostra | Ativo | Retorno EXP-011 | Retorno com volume | Expectativa EXP-011 | Expectativa com volume | Operações com volume |
|---|---|---:|---:|---:|---:|---:|
| Walk-forward | BTCUSDT | -0,28% | -0,48% | -2,77 | -5,19 | 28 |
| Walk-forward | ETHUSDT | -0,42% | -0,02% | -4,33 | -0,18 | 27 |
| Walk-forward | SOLUSDT | -0,22% | -0,38% | -2,12 | -4,34 | 26 |
| Janeiro OOS | BTCUSDT | -2,03% | -1,74% | -6,16 | -6,20 | 28 |
| Janeiro OOS | ETHUSDT | -0,31% | -0,37% | -1,06 | -1,56 | 24 |
| Janeiro OOS | SOLUSDT | -0,24% | -0,92% | -0,79 | -3,18 | 29 |

Os valores de expectativa são USDT líquidos por operação fechada. No OOS de janeiro, BTC teve uma perda total menor com o filtro, embora a perda por operação tenha aumentado ligeiramente. Em ETH e SOL pioraram ambas as medidas. No walk-forward, as janelas de setembro, outubro e novembro renderam em média −0,35%, −0,27% e −0,26% com o filtro.

As duas amostras cumpriram os mínimos de operações e o limite de drawdown. Nenhuma cumpriu os critérios de retorno positivo, consistência por ativo, expectativa superior à referência ou profit factor superior a 1. O intervalo mínimo parte da última execução, pelo que rejeitar um sinal também pode tornar elegível uma entrada posterior nas 24 horas seguintes.

## Verificação e reprodução

O motor aplicou o filtro de volume existente no fecho da vela de confirmação e manteve 96 velas entre entradas por ativo e direção. O ensaio verificou o volume dessa vela para cada operação fechada da candidata e o intervalo entre operações de cada direção. As 27 células de referência do walk-forward (incluindo treino e validação) reproduziram todos os valores arquivados do EXP-011 à precisão do CSV. O OOS histórico foi fixado em 1–26 de janeiro de 2026 antes da medição e começa com a carteira sem posições. O replay excluiu as velas de 27–31 de janeiro.

Os pesos por ativo são iguais, os shorts são simulados com dados spot e o drawdown reportado é o máximo entre as direções. Os dados originais são os ZIP mensais da Binance e os respetivos ficheiros de checksum. [Protocolo](protocolo.md) · [Resultados por célula](cells.csv) · [SHA-256 dos arquivos](SHA256SUMS)

Para repetir, colocar os arquivos de setembro a novembro de 2025 na primeira pasta e os de janeiro de 2026 na segunda. A partir da raiz do projeto, usar JDK 25 e Maven.

```sh
mvn -q -f backend/pom.xml compile dependency:build-classpath -Dmdep.outputFile=target/exp012-classpath.txt
cp_exp="backend/target/classes:$(cat backend/target/exp012-classpath.txt)"
classes_exp="$(mktemp -d)"
javac -cp "$cp_exp" -d "$classes_exp" backend/research/exp-{011-pullback-24h/Exp011,012-pullback-volume/Exp012}.java
java -Xmx1g -cp "$classes_exp:$cp_exp" Exp012 /dados/walk-forward /dados/oos
```

As rotas de investigação walk-forward aceitam a combinação `volumeFilter=true&conservative=false&pullbackEntry=true&minEntrySpacingCandles=96`. Usar os restantes parâmetros do protocolo, incluindo `enableShort=true` e `riskPercent=0.25`.
