# EXP-032 · Confirmação pela inclinação da EMA rápida

**Decisão: rejeitar a candidata e não promover.** Exigir inclinação favorável da EMA 9 nos quatro candles anteriores não alterou o replay.

| Amostra | Filtro de inclinação | Trades | Retorno líquido agregado | Expectativa média | Profit factor | Drawdown agregado | Comissões |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | desativado | 97 | −6,52% | −6,67 | 0,277 | 10,03% | 267,75 |
| Walk-forward maio–julho/2024 | EMA 9 favorável em 4 candles | 97 | −6,52% | −6,67 | 0,277 | 10,03% | 267,75 |
| Agosto/2024 OOS | desativado | 127 | −2,51% | −1,98 | 0,717 | 6,62% | 326,04 |
| Agosto/2024 OOS | EMA 9 favorável em 4 candles | 127 | −2,51% | −1,98 | 0,717 | 6,62% | 326,04 |

As duas variantes tiveram entradas, saídas, custos e risco idênticos. A candidata falhou o gate OOS: retorno e expectancy negativos, profit factor abaixo de `1` e drawdown acima de `4%`. A configuração de produção permanece inalterada.

Foi adicionado suporte de investigação para a confirmação da inclinação da EMA rápida, sem alterar os estudos anteriores. O replay foi executado pelo `Exp032` sobre os mesmos arquivos verificados do EXP-016. Após corrigir uma colisão de variável no suporte short, os testes Maven passaram com `mvn -q -Daether.syncContext.named.factory=rwlock-local test` (`BUILD SUCCESS`). O único aviso foi o self-attach do Mockito no JDK.
