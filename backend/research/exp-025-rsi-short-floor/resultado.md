# EXP-025 · Limite inferior de RSI para entradas short

**Decisão: rejeitar todas as candidatas e não promover.** Os limites mínimos de RSI short `40` e `45` produziram exatamente o mesmo replay que a referência `32`.

| Amostra | RSI mínimo short | Trades | Retorno líquido agregado | Expectativa média | Profit factor | Drawdown agregado | Comissões |
|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | 32 / 40 / 45 | 118 | −7,54% | −6,36 | 0,296 | 11,70% | 321,63 |
| Agosto/2024 OOS | 32 / 40 / 45 | 162 | −3,64% | −2,24 | 0,675 | 7,20% | 406,61 |

As três variantes tiveram entradas, saídas, custos e risco idênticos. Todas falharam o gate OOS: retorno e expectancy negativos, profit factor abaixo de `1` e drawdown acima de `4%`. A configuração de produção permanece inalterada.

O replay foi executado pelo `Exp025` sobre os mesmos arquivos verificados do EXP-016. Os testes Maven passaram com `mvn -q -Daether.syncContext.named.factory=rwlock-local test` (`BUILD SUCCESS`). O único aviso foi o self-attach do Mockito no JDK.
