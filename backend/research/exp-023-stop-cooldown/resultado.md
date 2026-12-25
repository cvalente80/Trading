# EXP-023 · Cooldown após stop

**Decisão: rejeitar as candidatas e não promover.** Os cooldowns de `48` e `96` candles produziram exatamente o mesmo replay que a referência `0`: não alteraram entradas, saídas, custos ou risco nas janelas testadas.

| Amostra | Cooldown | Trades | Retorno líquido agregado | Expectativa média* | Profit factor* | Drawdown agregado | Comissões | Turnover proxy |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | 0 referência | 118 | −7,54% | −6,36 | 0,296 | 11,70% | 321,63 | 321.630 |
| Walk-forward maio–julho/2024 | 48 | 118 | −7,54% | −6,36 | 0,296 | 11,70% | 321,63 | 321.630 |
| Walk-forward maio–julho/2024 | 96 | 118 | −7,54% | −6,36 | 0,296 | 11,70% | 321,63 | 321.630 |
| Agosto/2024 OOS | 0 referência | 162 | −3,64% | −2,24 | 0,675 | 7,20% | 406,61 | 406.610 |
| Agosto/2024 OOS | 48 | 162 | −3,64% | −2,24 | 0,675 | 7,20% | 406,61 | 406.610 |
| Agosto/2024 OOS | 96 | 162 | −3,64% | −2,24 | 0,675 | 7,20% | 406,61 | 406.610 |

\* Expectativa média e profit factor foram calculados a partir dos ganhos/perdas líquidos agregados do replay: no OOS, ganhos `750,69` USDT, perdas `1.112,92` USDT; no walk-forward, ganhos `314,90` USDT, perdas `1.064,86` USDT.

Todas as variantes falharam o gate OOS: retorno e expectancy negativos, profit factor abaixo de `1` e drawdown agregado acima de `4%`. O sizing manteve risco planeado de `0,25%` por operação, fee `0,10%` e slippage `0,05%`. A configuração de produção permanece inalterada.

O replay foi executado pelo `Exp023` sobre os mesmos arquivos verificados do EXP-016. `mvn test -q` ficou bloqueado por um lock de artefato no repositório Maven local (`~/.m2/repository/.locks/...spring-boot-starter-parent...lock`), não por falha de teste reportada.
