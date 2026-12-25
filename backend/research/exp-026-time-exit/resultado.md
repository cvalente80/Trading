# EXP-026 · Saída temporal máxima

**Decisão: rejeitar todas as candidatas e não promover.** As saídas após 24h (`96` candles) e 48h (`192` candles) produziram exatamente o mesmo replay que a referência sem limite (`0`).

| Amostra | Limite | Trades | Retorno líquido agregado | Expectativa média | Profit factor | Drawdown agregado | Comissões |
|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | 0 / 96 / 192 candles | 118 | −7,54% | −6,36 | 0,296 | 11,70% | 321,63 |
| Agosto/2024 OOS | 0 / 96 / 192 candles | 162 | −3,64% | −2,24 | 0,675 | 7,20% | 406,61 |

As três variantes tiveram entradas, saídas, custos e risco idênticos; nenhuma posição precisou de `TIME_EXIT` antes de outra saída. Todas falharam o gate OOS: retorno e expectancy negativos, profit factor abaixo de `1` e drawdown acima de `4%`. A configuração de produção permanece inalterada.

O replay foi executado pelo `Exp026` sobre os mesmos arquivos verificados do EXP-016. O suporte de `maxHoldingCandles`/`TIME_EXIT` já existia no motor; não foi necessária alteração operacional. Os testes Maven passaram com `mvn -q -Daether.syncContext.named.factory=rwlock-local test` (`BUILD SUCCESS`). O único aviso foi o self-attach do Mockito no JDK.
