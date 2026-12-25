# EXP-029 · Filtro de volume relativo

**Decisão: rejeitar todas as candidatas e não promover.** O filtro reduziu trades e custos, mas não criou edge positivo nem respeitou o gate de drawdown.

| Amostra | Filtro | Trades | Retorno líquido agregado | Expectativa média | Profit factor | Drawdown agregado | Comissões |
|---|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | desativado referência | 118 | −7,54% | −6,36 | 0,296 | 11,70% | 321,63 |
| Walk-forward maio–julho/2024 | máximo 2,0× | 37 | −2,57% | −6,83 | 0,280 | 5,23% | 102,58 |
| Walk-forward maio–julho/2024 | máximo 3,0× | 52 | −3,82% | −7,27 | 0,259 | 6,73% | 143,79 |
| Agosto/2024 OOS | desativado referência | 162 | −3,64% | −2,24 | 0,675 | 7,20% | 406,61 |
| Agosto/2024 OOS | máximo 2,0× | 43 | −0,95% | −2,22 | 0,683 | 3,47% | 108,51 |
| Agosto/2024 OOS | máximo 3,0× | 61 | −1,00% | −1,64 | 0,765 | 4,01% | 153,64 |

As candidatas exigiram volume acima da média e limitaram o volume relativo máximo. Ambas falharam o gate OOS por retorno e expectancy negativos e profit factor abaixo de `1`; a variante `2,0×` também permaneceu abaixo do critério de retorno, apesar de drawdown OOS dentro de `4%`. A configuração de produção permanece inalterada.

O replay foi executado pelo `Exp029` sobre os mesmos arquivos verificados do EXP-016. Os testes Maven passaram com `mvn -q -Daether.syncContext.named.factory=rwlock-local test` (`BUILD SUCCESS`). O único aviso foi o self-attach do Mockito no JDK.
