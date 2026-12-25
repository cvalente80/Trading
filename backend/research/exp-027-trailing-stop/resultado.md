# EXP-027 · Trailing stop baseado em ATR

**Decisão: rejeitar todas as candidatas e não promover.** Os trailing stops reduziram a perda relativa face à referência, mas não criaram edge positivo e falharam o gate OOS.

| Amostra | Trailing | Trades | Retorno líquido agregado | Expectativa média | Profit factor | Drawdown agregado | Comissões |
|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | 0 referência | 118 | −7,54% | −6,36 | 0,296 | 11,70% | 321,63 |
| Walk-forward maio–julho/2024 | 1,0 ATR | 120 | −5,76% | −4,80 | 0,176 | 7,75% | 325,62 |
| Walk-forward maio–julho/2024 | 1,5 ATR | 120 | −5,83% | −4,86 | 0,253 | 8,18% | 325,68 |
| Agosto/2024 OOS | 0 referência | 162 | −3,64% | −2,24 | 0,675 | 7,20% | 406,61 |
| Agosto/2024 OOS | 1,0 ATR | 163 | −4,67% | −2,86 | 0,395 | 6,24% | 407,86 |
| Agosto/2024 OOS | 1,5 ATR | 162 | −5,25% | −3,23 | 0,426 | 7,86% | 405,74 |

Apesar de `1,0 ATR` reduzir o drawdown agregado no OOS, as duas candidatas tiveram retorno, expectancy e profit factor negativos. Não foram promovidas apenas por serem menos negativas em algumas métricas; a configuração de produção permanece inalterada.

O replay foi executado pelo `Exp027` sobre os mesmos arquivos verificados do EXP-016. O suporte de trailing stop já existia no motor. Os testes Maven passaram com `mvn -q -Daether.syncContext.named.factory=rwlock-local test` (`BUILD SUCCESS`). O único aviso foi o self-attach do Mockito no JDK.
