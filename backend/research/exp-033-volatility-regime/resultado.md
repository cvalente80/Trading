# EXP-033 · Filtro de regime de volatilidade

**Decisão: rejeitar todas as candidatas e não promover.** O filtro reduziu operações e custos, mas não passou o gate OOS.

| Amostra | Limite ATR/média ATR(50) | Trades | Retorno líquido agregado | Expectativa média | Profit factor | Drawdown agregado | Comissões |
|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | sem filtro | 118 | −7,54% | −6,36 | 0,296 | 11,70% | 321,63 |
| Walk-forward maio–julho/2024 | 0,75 | 87 | −5,41% | −6,21 | 0,286 | 9,04% | 220,01 |
| Walk-forward maio–julho/2024 | 1,00 | 44 | −2,10% | −4,78 | 0,389 | 5,22% | 97,78 |
| Agosto/2024 OOS | sem filtro | 162 | −3,64% | −2,24 | 0,675 | 7,20% | 406,61 |
| Agosto/2024 OOS | 0,75 | 109 | −1,44% | −1,30 | 0,801 | 6,01% | 256,52 |
| Agosto/2024 OOS | 1,00 | 47 | +0,15% | +0,31 | 1,052 | 3,17% | 104,64 |

O resultado agregado de holdout da variante `1,00` foi positivo, mas o critério congelado exige OOS positivo no walk-forward reservado: o OOS produziu `−2,10%`, expectancy `−4,78` e PF `0,389`. Por isso a candidata foi rejeitada e a configuração de produção permanece inalterada.

O filtro foi implementado como `ATR(14) / média dos ATR(14) dos 50 candles anteriores`. O replay foi executado pelo `Exp033` sobre os mesmos arquivos verificados do EXP-016. Após corrigir o tratamento de valores infinitos nos marcadores de investigação, os testes Maven passaram com `mvn -q -Daether.syncContext.named.factory=rwlock-local test` (`BUILD SUCCESS`). O único aviso foi o self-attach do Mockito no JDK.
