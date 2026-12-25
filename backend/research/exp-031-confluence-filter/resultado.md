# EXP-031 · Filtro combinado de volume e distância à EMA

**Decisão: rejeitar a combinação e não promover.** O filtro combinado reduziu operações, custos e drawdown, mas não produziu edge positivo.

| Amostra | Configuração | Trades | Retorno líquido agregado | Expectativa média | Profit factor | Drawdown agregado | Comissões |
|---|---|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | Referência | 118 | −7,54% | −6,36 | 0,296 | 11,70% | 321,63 |
| Walk-forward maio–julho/2024 | Volume 2,0× | 37 | −2,57% | −6,83 | 0,280 | 5,23% | 102,58 |
| Walk-forward maio–julho/2024 | EMA 1,0 ATR | 74 | −4,81% | −6,44 | 0,252 | 7,97% | 195,05 |
| Walk-forward maio–julho/2024 | Combinado | 19 | −1,58% | −8,08 | 0,180 | 3,26% | 47,49 |
| Agosto/2024 OOS | Referência | 162 | −3,64% | −2,24 | 0,675 | 7,20% | 406,61 |
| Agosto/2024 OOS | Volume 2,0× | 43 | −0,95% | −2,22 | 0,683 | 3,47% | 108,51 |
| Agosto/2024 OOS | EMA 1,0 ATR | 113 | −2,85% | −2,51 | 0,622 | 6,31% | 288,01 |
| Agosto/2024 OOS | Combinado | 29 | −0,59% | −2,02 | 0,696 | 2,55% | 73,37 |

Embora a combinação tenha ficado dentro do limite de drawdown no OOS, falhou por retorno e expectancy negativos e profit factor abaixo de `1`. Não foi promovida; a configuração de produção permanece inalterada.

O replay foi executado pelo `Exp031` sobre os mesmos arquivos verificados do EXP-016. Os testes Maven passaram com `mvn -q -Daether.syncContext.named.factory=rwlock-local test` (`BUILD SUCCESS`). O único aviso foi o self-attach do Mockito no JDK.
