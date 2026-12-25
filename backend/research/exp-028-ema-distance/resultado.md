# EXP-028 · Distância máxima da entrada à EMA em ATR

**Decisão: rejeitar todas as candidatas e não promover.** O limite de `1,0 ATR` melhorou o retorno relativo, mas não criou edge positivo; `1,5 ATR` também falhou o gate OOS.

| Amostra | Limite | Trades | Retorno líquido agregado | Expectativa média | Profit factor | Drawdown agregado | Comissões |
|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | ∞ referência | 118 | −7,54% | −6,36 | 0,296 | 11,70% | 321,63 |
| Walk-forward maio–julho/2024 | 1,0 ATR | 74 | −4,81% | −6,44 | 0,252 | 7,97% | 195,05 |
| Walk-forward maio–julho/2024 | 1,5 ATR | 105 | −6,79% | −6,42 | 0,282 | 10,68% | 283,88 |
| Agosto/2024 OOS | ∞ referência | 162 | −3,64% | −2,24 | 0,675 | 7,20% | 406,61 |
| Agosto/2024 OOS | 1,0 ATR | 113 | −2,85% | −2,51 | 0,622 | 6,31% | 288,01 |
| Agosto/2024 OOS | 1,5 ATR | 137 | −3,42% | −2,48 | 0,635 | 6,99% | 348,05 |

As duas candidatas falharam o gate OOS: retorno e expectancy negativos, profit factor abaixo de `1` e drawdown acima de `4%`. A variante `1,0 ATR` reduziu perdas, trades, custos e drawdown, mas não foi promovida por não demonstrar edge positivo. A configuração de produção permanece inalterada.

Para esta experiência, o filtro de investigação foi implementado como `abs(close − EMA rápida) / ATR`, mantendo os estudos anteriores inalterados porque usavam limite infinito. O replay foi executado pelo `Exp028` sobre os mesmos arquivos verificados do EXP-016. Os testes Maven passaram com `mvn -q -Daether.syncContext.named.factory=rwlock-local test` (`BUILD SUCCESS`). O único aviso foi o self-attach do Mockito no JDK.
