# Registo de experiências de walk-forward

Este ficheiro é o diário persistente das experiências. Os resultados são simulados e não autorizam ordens reais.

## Protocolo comum

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`
- Estratégia: `DAY` (`15m`)
- Fee: `0,1%`
- Slippage: `0,05%`
- Risco por trade: `0,5%`
- Walk-forward: janelas contíguas, 50% treino / 20% validação / 30% OOS
- Baseline fixo: confirmação `0`, stop `2 ATR`, target `4 ATR`, long-only
- Métricas agregadas abaixo: soma dos retornos OOS, pior drawdown, soma de trades e média simples de expectancy/profit factor por célula OOS.

## Resultados registados

| ID | Configuração | Candles/janela | Lado | Retorno OOS total | Drawdown máx. | Trades | Expectancy média | Profit factor médio | Baseline comparável |
|---|---|---:|---|---:|---:|---:|---:|---:|---|
| EXP-001 | Baseline: confirmação 0 / stop 2 / target 4 | 2.000 | Long | -10,51% | 4,92% | 39 | -17,52 | 0,45 | — |
| EXP-002 | Confirmação 1 / stop 2,5 / target 2 | 2.000 | Long | -9,07% | 4,00% | 38 | -18,17 | 0,21 | EXP-001 |
| EXP-003 | Confirmação 1 / stop 2,5 / target 3 | 2.000 | Long | -9,94% | 4,41% | 38 | -19,21 | 0,28 | EXP-001 |
| EXP-004 | Confirmação 1 / stop 2,5 / target 2 | 2.000 | Long + short | -8,42% | 4,00% | 87 | -9,06 | 0,36 | EXP-001 |
| EXP-005 | Confirmação 1 / stop 2,5 / target 2 + filtros conservadores | 2.000 | Long + short | -0,51% | 0,44% | 4 | -5,71 | 0,00 | EXP-001 |
| EXP-006 | Confirmação 1 / stop 2,5 / target 2 | 3.000 | Long + short | -6,54% | 2,50% | 103 | -6,59 | 0,45 | EXP-001 |
| EXP-007 | OOS congelado; confirmação 1 / stop 2,5 / target 2 | 3.000 | Long + short | -6,54% | 2,50% | 103 | -6,59 | 0,45 | EXP-001 |

## Conclusões sem ajuste retroativo

- EXP-004 foi a melhor candidata no estudo de 2.000 candles por retorno, expectancy e número de trades, mas permaneceu negativa.
- EXP-006 é a repetição da mesma configuração num OOS mais longo e continua negativa; por isso a configuração não está validada.
- EXP-005 tem drawdown baixo, mas apenas 4 trades e profit factor 0; não é uma evidência robusta.
- Nenhuma experiência deve ser promovida para capital real.

## EXP-007 — métricas adicionais

Resultado agregado registado: Sharpe médio `-1,31`, Sortino médio `-1,01`, Calmar médio `-0,45`, exposição média `11,14%`, exposição máxima `100%` e máximo de `6` perdas consecutivas. Estes valores foram calculados pela implementação disponível no endpoint no momento do registo; a revisão candle a candle deve substituir estes campos antes de usar métricas de risco como critério de seleção.

## Revisão candle a candle

Após a implementação da equity curve por candle, a repetição do OOS congelado produziu: retorno total `-7,11%`, drawdown máximo `2,97%`, `107` trades, expectancy média `-6,43`, profit factor médio `0,46`, Sharpe médio `-1,32`, Sortino médio `-0,46`, Calmar médio `-0,42`, exposição média reportada `0,46%`, exposição máxima `1,86%` e máximo de `7` perdas consecutivas. O baseline correspondente produziu retorno `-8,30%`, drawdown `3,27%`, `51` trades, expectancy `-18,40`, profit factor `0,58`, Sharpe `-0,97`, Sortino `-0,24`, Calmar `-0,41`, exposição média `0,49%`, exposição máxima `3,12%` e máximo de `7` perdas consecutivas.

## Resultado final com exposição por notional

Após a correção da exposição para notional efetivo por candle, o OOS congelado ficou em `-7,11%` de retorno, `2,97%` de drawdown, `107` trades, expectancy `-6,43`, profit factor `0,46`, Sharpe `-1,32`, Sortino `-0,46`, Calmar `-0,42`, exposição média `2,88%`, exposição máxima `50,10%` e `7` perdas consecutivas. O baseline ficou em `-8,30%`, `3,27%`, `51` trades, expectancy `-18,40`, profit factor `0,58`, Sharpe `-0,97`, Sortino `-0,24`, Calmar `-0,41`, exposição média `4,25%`, exposição máxima `99,19%` e `7` perdas consecutivas.

Novos resultados devem ser acrescentados como nova linha, sem reescrever resultados anteriores.
