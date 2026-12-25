# EXP-030 · Filtro de força de tendência por ADX

**Decisão: rejeitar todas as candidatas e não promover.** Os filtros ADX mínimo `20` e `25` produziram exatamente o mesmo replay que a referência sem filtro.

| Amostra | ADX | Trades | Retorno líquido agregado | Expectativa média | Profit factor | Drawdown agregado | Comissões |
|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | desativado / 20 / 25 | 118 | −7,54% | −6,36 | 0,296 | 11,70% | 321,63 |
| Agosto/2024 OOS | desativado / 20 / 25 | 162 | −3,64% | −2,24 | 0,675 | 7,20% | 406,61 |

As três variantes tiveram entradas, saídas, custos e risco idênticos. Todas falharam o gate OOS: retorno e expectancy negativos, profit factor abaixo de `1` e drawdown acima de `4%`. A configuração de produção permanece inalterada.

O replay foi executado pelo `Exp030` sobre os mesmos arquivos verificados do EXP-016. Os testes Maven passaram com `mvn -q -Daether.syncContext.named.factory=rwlock-local test` (`BUILD SUCCESS`). O único aviso foi o self-attach do Mockito no JDK.
