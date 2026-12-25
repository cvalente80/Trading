# EXP-022 · Filtro mínimo de alvo face aos custos

**Decisão: rejeitar todas as candidatas e não promover.** O filtro `1,0×` e `1,5×` produziu exatamente as mesmas entradas e saídas neste replay; apenas o limite `2,0×` removeu uma operação em BTC. Reduzir o múltiplo não criou edge.

| Amostra | Múltiplo | Trades | Retorno líquido agregado | Expectativa média | Profit factor agregado | Drawdown agregado | Comissões | Turnover notional proxy |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward maio–julho/2024 | 1,0× | 128 | −8,39% | −6,52 | 0,280 | 13,09% | 371,49 | 371.490 |
| Walk-forward maio–julho/2024 | 1,5× | 125 | −8,22% | −6,54 | 0,282 | 12,74% | 355,43 | 355.430 |
| Walk-forward maio–julho/2024 | 2,0× referência | 118 | −7,54% | −6,36 | 0,296 | 11,70% | 321,63 | 321.630 |
| Agosto/2024 OOS | 1,0× | 163 | −3,76% | −2,30 | 0,667 | 7,20% | 411,23 | 411.230 |
| Agosto/2024 OOS | 1,5× | 163 | −3,76% | −2,30 | 0,667 | 7,20% | 411,23 | 411.230 |
| Agosto/2024 OOS | 2,0× referência | 162 | −3,64% | −2,24 | 0,675 | 7,20% | 406,61 | 406.610 |

O turnover é um proxy de notional executado calculado como `comissões / 0,10%`; não inclui uma decomposição independente de slippage. O sizing manteve risco planeado de `0,25%` por operação, com fee `0,10%` e slippage `0,05%` por execução. Todas as variantes falharam o gate OOS: retorno e expectancy negativos, profit factor abaixo de `1` e drawdown acima de `4%` quando agregado por células.

O comando usado foi o replay Java `Exp022` sobre os mesmos arquivos Binance verificados do EXP-016, com `ReplayBacktester`/`BacktestComparison` e as mesmas janelas do EXP-021. O filtro `2,0×` permanece a referência; nenhuma alteração operacional foi feita.
