# Registo de experiências de walk-forward

## EXP-056 — Protocolo cross-sectional congelado

Foi registado, antes da execução, o protocolo do EXP-056 para selecionar o ativo mais forte e o mais fraco entre BTCUSDT, ETHUSDT e SOLUSDT, usando ranking de retorno de 20 candles, rebalanceamento horário, desempates fixos, no máximo uma posição long e uma short e risco máximo simultâneo de 0,50%. A referência, custos, execução e gate OOS também ficaram fixados. Nenhum replay foi executado nesta etapa. Detalhes em [protocolo do EXP-056](exp-056-cross-sectional/protocolo.md).

## EXP-055 — Tendência em 1h a partir dos candles de 15m

O runner foi corrigido para comparar a referência em 15m com a candidata nos candles 1h agregados deterministicamente. A candidata obteve no OOS `−0,95%`, expectancy média `−10,07`, PF médio `0,172`, drawdown máximo `1,07%`, `10` trades e fees `12,70`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-055](exp-055-1h-trend/resultado.md).

## EXP-055 — Protocolo de tendência em 1h congelado

Foi registado, antes da execução, o protocolo do EXP-055 para agregar deterministicamente candles de 15m em candles UTC de 1h e testar EMA 20/50, stop `2 ATR` e alvo `4 ATR`. Foram congeladas as regras de agregação, execução intrabar, períodos, custos, sizing e gate OOS. Nenhum replay foi executado nesta etapa. Detalhes em [protocolo do EXP-055](exp-055-1h-trend/protocolo.md).

## EXP-054 — Breakout Donchian com saída estrutural

Foi executado o protocolo congelado do breakout Donchian de 20 candles, ATR(14), stop `2 ATR` e alvo `4 ATR`, comparado com a referência EMA 9/21. No OOS, a candidata obteve `−3,95%`, expectancy média `−1,28`, PF médio `0,864`, drawdown máximo `5,96%`, `338` trades, fees `763,02` e turnover estimado `763.016,56`. Falhou todos os critérios do gate OOS e foi rejeitada. Detalhes em [EXP-054](exp-054-donchian-breakout/resultado.md).

## EXP-054 — Protocolo Donchian congelado

O protocolo do EXP-054 foi registado antes da execução. A hipótese muda a arquitetura para breakout Donchian de 20 candles, com ATR(14), stop `2 ATR`, alvo `4 ATR`, regras intrabar explícitas e os mesmos candles, períodos, execução, custos, sizing e gate OOS do estudo anterior. Nenhum replay foi executado nesta etapa. Detalhes em [protocolo do EXP-054](exp-054-donchian-breakout/protocolo.md).

## Validação temporal da variante short-only do EXP-053

Uma validação mensal independente, com todos os parâmetros congelados, não confirmou a promoção. A candidata foi negativa em maio (`−3,50%`), junho (`−1,44%`) e julho (`−0,99%`), e só agosto foi positivo (`+0,86%`). Agregada nos quatro meses, obteve `−5,08%`, expectancy média `−2,25`, PF médio `0,788`, drawdown máximo `3,73%` e `239` trades. O resultado do EXP-053 foi considerado dependente da janela; a variante short-only não deve ser promovida. Detalhes em [validação temporal](temporal-validation-short-only/resultado.md).

## EXP-053 — Short-only sem saída por cruzamento

Foi testada a variante short-only sem saída por cruzamento contra a referência long+short sem saída por cruzamento, mantendo os mesmos candles, períodos, execução, custos e sizing. No OOS, a candidata obteve `+0,86%`, expectancy média `+1,01`, PF médio `1,207`, drawdown máximo `2,45%`, `66` trades, fees `160,17` e turnover estimado `160.171,63`. Passou os quatro critérios do gate OOS. A configuração operacional não foi alterada automaticamente; a candidata fica recomendada para revisão de robustez antes de eventual promoção. Detalhes em [EXP-053](exp-053-short-only-no-crossover/resultado.md).

## EXP-052 — Remoção da saída por cruzamento contrário

Foi testada a remoção das saídas `BEARISH_CROSS`/`BULLISH_CROSS`, mantendo a referência, candles, períodos, execução, sizing, fees, slippage e gate OOS. No OOS, a candidata obteve `−1,15%`, expectancy média `−1,16`, PF médio `0,882`, drawdown máximo `2,45%`, `116` trades, fees `278,50` e turnover estimado `278.495,73`. Melhorou face à referência, mas falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-052](exp-052-no-crossover-exit/resultado.md).

## Encerramento da família `minTargetCostMultiple`

A família EXP-047–EXP-051 foi encerrada sem promoção. Os múltiplos de `5,0` a `9,0` reduziram trades, fees e drawdown, mas nenhum passou o gate OOS de retorno líquido positivo, expectancy positiva e profit factor acima de `1`. Foi feita uma decomposição diagnóstica por símbolo, direção, tipo de saída e regime antes de escolher o EXP-052. Detalhes em [encerramento da família](target-cost-family-closure.md).

## EXP-051 — Filtro de alvo mínimo a 9× o custo

Foi testado `minTargetCostMultiple = 9,0` contra a referência `2,0`, mantendo os mesmos candles, janelas, execução, custos e sizing. No OOS, a candidata obteve `−0,33%`, expectancy média `−2,75`, PF médio `0,843`, drawdown máximo `1,10%`, `28` trades, fees `36,20` e turnover estimado `36.199,36`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-051](exp-051-target-cost-9x/resultado.md).

## EXP-050 — Filtro de alvo mínimo a 8× o custo

Foi testado `minTargetCostMultiple = 8,0` contra a referência `2,0`, mantendo os mesmos dados, janelas, custos e sizing. No OOS, a candidata obteve `−0,21%`, expectancy média `−0,06`, PF médio `0,976`, drawdown máximo `1,29%`, `37` trades, fees `51,33` e turnover estimado `51.330,56`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-050](exp-050-target-cost-8x/resultado.md).

## EXP-049 — Filtro de alvo mínimo a 7× o custo

Foi testado `minTargetCostMultiple = 7,0` contra a referência `2,0`, mantendo os mesmos dados, janelas, custos e sizing. No OOS, a candidata obteve `−0,32%`, expectancy média `+0,66`, PF médio `1,281`, drawdown máximo `1,76%`, `48` trades, fees `71,52` e turnover estimado `71.519,37`. Passou expectancy, PF e drawdown, mas falhou retorno líquido positivo; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-049](exp-049-target-cost-7x/resultado.md).

## EXP-048 — Filtro de alvo mínimo a 6× o custo

Foi testado `minTargetCostMultiple = 6,0` contra a referência `2,0`, mantendo os mesmos dados, janelas, custos e sizing. No OOS, a candidata obteve `−0,50%`, expectancy média `+0,99`, PF médio `1,602`, drawdown máximo `2,49%`, `68` trades, fees `113,38` e turnover estimado `113.384,28`. Passou expectancy, PF e drawdown, mas falhou retorno líquido positivo; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-048](exp-048-target-cost-6x/resultado.md).

## EXP-047 — Filtro de alvo mínimo a 5× o custo

Foi testado `minTargetCostMultiple = 5,0` contra a referência `2,0`, mantendo os mesmos dados, janelas, custos e sizing. No OOS, a candidata obteve `−1,46%`, expectancy média `−1,02`, PF médio `0,917`, drawdown máximo `2,58%`, `85` trades, fees `154,08` e turnover estimado `154.082,42`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-047](exp-047-target-cost-5x/resultado.md).

## EXP-046 — Espaçamento mínimo de 1 vela entre entradas

Foi testado `minEntrySpacingCandles = 1` contra a referência `0`, mantendo os mesmos dados, janelas, custos e sizing. No OOS, a candidata reproduziu a referência: `−3,64%`, expectancy média `−2,22`, PF médio `0,683`, drawdown máximo `3,18%`, `162` trades, fees `406,61` e turnover estimado `406.605,96`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-046](exp-046-entry-spacing-1/resultado.md).

## EXP-045 — Espaçamento mínimo de 2 velas entre entradas

Foi testado `minEntrySpacingCandles = 2` contra a referência `0`, mantendo os mesmos dados, janelas, custos e sizing. No OOS, a candidata reproduziu a referência: `−3,64%`, expectancy média `−2,22`, PF médio `0,683`, drawdown máximo `3,18%`, `162` trades, fees `406,61` e turnover estimado `406.605,96`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-045](exp-045-entry-spacing-2/resultado.md).

## EXP-044 — Espaçamento mínimo de 3 velas entre entradas

Foi testado `minEntrySpacingCandles = 3` contra a referência `0`, mantendo os mesmos dados, janelas, custos e sizing. No OOS, a candidata obteve `−3,75%`, expectancy média `−2,30`, PF médio `0,672`, drawdown máximo `3,18%`, `160` trades, fees `400,80` e turnover estimado `400.799,52`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-044](exp-044-entry-spacing-3/resultado.md).

## EXP-043 — Espaçamento mínimo de 6 velas entre entradas

Foi testado `minEntrySpacingCandles = 6` contra a referência `0`, mantendo os mesmos dados, janelas, custos e sizing. No OOS, a candidata obteve `−3,67%`, expectancy média `−2,30`, PF médio `0,673`, drawdown máximo `3,18%`, `153` trades, fees `384,20` e turnover estimado `384.201,44`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-043](exp-043-entry-spacing-6/resultado.md).

## EXP-042 — Espaçamento mínimo de 12 velas entre entradas

Foi testado `minEntrySpacingCandles = 12` contra a referência `0`, mantendo os mesmos dados, janelas, custos e sizing. No OOS, a candidata obteve `−3,88%`, expectancy média `−2,87`, PF médio `0,603`, drawdown máximo `2,91%`, `132` trades, fees `334,10` e turnover estimado `334.097,61`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-042](exp-042-entry-spacing-12/resultado.md).

## EXP-041 — Espaçamento mínimo de 24 velas entre entradas

Foi testado `minEntrySpacingCandles = 24` contra a referência `0`, mantendo os mesmos dados, janelas, custos e sizing. No OOS, a candidata obteve `−2,90%`, expectancy média `−2,43`, PF médio `0,657`, drawdown máximo `2,59%`, `117` trades, fees `295,40` e turnover estimado `295.403,78`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-041](exp-041-entry-spacing-24/resultado.md).

## EXP-040 — Filtro de alvo mínimo a 4× o custo

Foi testado `minTargetCostMultiple = 4,0` contra a referência `2,0`, mantendo os mesmos dados, janelas, custos e sizing. No OOS, a candidata obteve `−1,82%`, expectancy média `−1,35`, PF médio `0,874`, drawdown máximo `3,18%`, `118` trades, fees `246,53` e turnover estimado `246.534,77`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-040](exp-040-target-cost-4x/resultado.md).

## EXP-039 — Espaçamento mínimo de 48 velas entre entradas

Foi testado `minEntrySpacingCandles = 48` contra a referência `0`, mantendo os mesmos dados, janelas, custos e sizing. No OOS, a candidata obteve `−3,14%`, expectancy média `−3,39`, PF médio `0,555`, drawdown máximo `2,35%`, `91` trades, fees `228,62` e turnover estimado `228.615,66`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-039](exp-039-entry-spacing-48/resultado.md).

## EXP-038 — Filtro de alvo mínimo a 3× o custo

Foi testado `minTargetCostMultiple = 3,0` contra a referência `2,0`, mantendo os mesmos dados, janelas, custos e sizing. No OOS, a candidata obteve `−2,14%`, expectancy média `−1,39`, PF médio `0,798`, drawdown máximo `3,18%`, `142` trades, fees `325,97` e turnover estimado `325.970,55`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-038](exp-038-target-cost-3x/resultado.md).

## EXP-037 — Confirmação de entrada por três velas

Foi testada a exigência de três velas de confirmação após o cruzamento EMA 9/21. No OOS, a candidata obteve `−0,74%`, expectancy média `−0,56`, PF médio `0,918`, drawdown máximo `2,51%`, `122` trades, fees `287,91` e turnover estimado `287.913,32`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-037](exp-037-three-candle-confirmation/resultado.md).

## EXP-036 — Confirmação de entrada por duas velas

Foi testada a exigência de duas velas de confirmação após o cruzamento EMA 9/21. No OOS, a candidata obteve `−2,44%`, expectancy média `−1,84`, PF médio `0,730`, drawdown máximo `2,36%`, `133` trades, fees `323,96` e turnover estimado `323.959,92`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-036](exp-036-two-candle-confirmation/resultado.md).

## EXP-035 — Banda RSI neutra ativa

Foi ativado o filtro RSI(14), com banda `35–50` para long e `50–65` para short, uma hipótese não medida nos EXP-024/025 porque nesses estudos o filtro RSI permaneceu desativado. No OOS, a candidata obteve `−1,33%`, expectancy média `−3,90`, PF médio `0,484`, drawdown máximo `1,32%`, `34` trades, fees `90,19` e turnover estimado `90.192,62`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-035](exp-035-rsi-neutral-band/resultado.md).

## EXP-034 — Geometria 1,5 ATR / 3 ATR

Foram recuperados os candles verificados do EXP-033 em `/private/tmp/crypto-exp016-data.pUMXzB`; todos os 12 checksums coincidiram. O replay da candidata stop `1,5 ATR` / alvo `3 ATR` produziu `−3,64%` no OOS, expectancy média `−2,42`, PF médio `0,682`, drawdown máximo `3,49%`, `151` trades, fees `445,99` e turnover estimado `445.994,31`. Falhou retorno, expectancy e PF; foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-034](exp-034-risk-reward/resultado.md).

Este ficheiro é o diário persistente das experiências. Os resultados são simulados e não autorizam ordens reais.

A investigação da variante DAY long-only de 15 minutos está encerrada. O [arquivo da estratégia](archive/day-long-only-15m/README.md) reúne a decisão de encerramento e os relatórios detalhados.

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

## EXP-016 — Break-even após +1 ATR

O estudo do stop movido para o preço de entrada após um avanço favorável de 1 ATR foi rejeitado. No walk-forward de maio–julho de 2024, o retorno líquido médio passou de `−0,18%` para `−0,27%`, a expectancy de `−1,97` para `−2,91` USDT por operação e o profit factor de `0,622` para `0,421`. No OOS de agosto, o retorno melhorou marginalmente de `−1,05%` para `−0,98%`, mas o profit factor caiu de `0,479` para `0,407` e a expectancy permaneceu negativa. A implementação e os detalhes estão em [EXP-016](exp-016-pullback-breakeven/resultado.md).

## EXP-017 — Rejeição direcional na vela de pullback

A hipótese exigiu que a vela que toca a EMA fechasse no quartil favorável do próprio range antes da confirmação. Foi rejeitada: no walk-forward maio–julho de 2024 o retorno médio foi `−0,21%`, expectancy `−2,61` e profit factor `0,538`; no OOS de agosto o retorno foi `−1,00%`, expectancy `−3,08` e profit factor `0,481`. A redução de frequência não produziu edge positivo. A implementação ficou restrita ao suporte de investigação e não foi promovida à aplicação operacional. Detalhes em [EXP-017](exp-017-pullback-rejection/resultado.md).

## EXP-018 — Profundidade máxima do pullback de 0,5 ATR

A hipótese limitou a profundidade da vela que toca a EMA rápida a 0,5 ATR. Foi rejeitada: no walk-forward o retorno médio foi `−0,18%`, expectancy `−2,05` e profit factor `0,596`; no OOS de agosto o retorno melhorou para `−0,90%`, mas expectancy permaneceu `−2,71` e profit factor `0,524`. O resultado fora da amostra não foi positivo. Detalhes em [EXP-018](exp-018-pullback-shallow/resultado.md).

## EXP-019 — Confirmação próxima da EMA

A candidata exigiu que a vela de confirmação fechasse no máximo 0,5 ATR além da EMA rápida. No walk-forward obteve `−0,16%`, expectancy `−2,01` e PF `0,603`; no OOS de agosto obteve `−0,63%`, expectancy `−1,99` e PF `0,613`. Apesar da melhoria relativa, não houve lucro positivo fora da amostra, por isso não foi promovida. Detalhes em [EXP-019](exp-019-pullback-near-confirmation/resultado.md).

## EXP-020 — Trend following multi-timeframe

A candidata usou EMA 9/21 em 15 minutos com filtro de tendência superior, stop 2 ATR, objetivo 4 ATR, sizing de risco de 0,25% e filtro de custos de 2×. No walk-forward obteve `−0,84%` e no OOS `−1,21%`, embora tenha reduzido drawdown e custos. Como o OOS continuou negativo, não foi promovida. Detalhes em [EXP-020](exp-020-mtf-trend/resultado.md).

## EXP-021 — Redução de turnover com 96 velas entre entradas

A candidata reduziu aproximadamente 60% das entradas e das comissões, mas não criou edge: o retorno OOS foi `−0,88%`, expectancy `−3,98` e PF `0,477`, contra `−1,21%`, `−2,24` e `0,675` sem espaçamento. Foi rejeitada e não implementada operacionalmente. Detalhes em [EXP-021](exp-021-turnover/resultado.md).

## EXP-022 — Filtro mínimo de alvo face aos custos

A redução do múltiplo mínimo de custo para `1,0×` ou `1,5×` não criou edge. No OOS de agosto ambas deram `−3,76%`, expectancy `−2,30` e PF `0,667`; a referência `2,0×` deu `−3,64%`, `−2,24` e `0,675`. Todas falharam o gate de retorno/expectancy/PF/drawdown e foram rejeitadas. Detalhes em [EXP-022](exp-022-cost-threshold/resultado.md).

## EXP-008 — DAY long-only fora da amostra

Janela de `2026-11-26T00:00:00Z` (inclusive) a `2026-12-23T00:00:00Z` (exclusive), posterior ao checkpoint de 25 de novembro. Foram validadas 2.592 velas fechadas de 15 minutos em cada par, sem lacunas nem sobreposições. Os preços e volumes vieram das [velas Spot da Binance](https://github.com/binance/binance-spot-api-docs/blob/master/rest-api.md#klinecandlestick-data).

O [protocolo](oos-long-only-2026-12-23.json) foi registado às `2026-12-23T23:35:30Z` antes de obter as velas. Ambas as configurações usaram 10.000 USDT simulados por par, EMA 9/21, filtro de regime baixista, risco planeado de 0,50% por operação, comissão de 0,10% e slippage de 0,05% por execução. O replay usa o período inicial de cálculo de indicadores do motor e o slippage como único ajustamento de preço. O limite de drawdown de 4,00% por par e o retorno líquido médio positivo foram definidos como critérios de aprovação da candidata neste teste.

| Par | Configuração (confirmação / stop ATR / objetivo ATR) | Retorno líquido | Drawdown máx. | Trades fechados | Resultado médio (USDT/trade) | Profit factor | Buy-and-hold bruto |
|---|---|---:|---:|---:|---:|---:|---:|
| BTCUSDT | Candidata (1 / 2,5 / 2) | −1,03% | 1,72% | 12 | −8,55 | 0,54 | −21,21% |
| BTCUSDT | Referência (0 / 2 / 4) | −0,04% | 1,39% | 12 | −0,32 | 0,99 | −21,21% |
| ETHUSDT | Candidata (1 / 2,5 / 2) | −1,33% | 2,36% | 11 | −12,11 | 0,47 | −9,31% |
| ETHUSDT | Referência (0 / 2 / 4) | −1,30% | 2,18% | 9 | −14,46 | 0,50 | −9,31% |
| SOLUSDT | Candidata (1 / 2,5 / 2) | −1,32% | 1,55% | 10 | −13,24 | 0,43 | −15,08% |
| SOLUSDT | Referência (0 / 2 / 4) | −3,36% | 3,95% | 12 | −28,03 | 0,15 | −15,08% |

| Configuração | Retorno líquido médio dos pares | Pior drawdown individual | Trades fechados | Resultado médio (USDT/trade) |
|---|---:|---:|---:|---:|
| Candidata | −1,23% | 2,36% | 33 | −11,16 |
| Referência | −1,57% | 3,95% | 33 | −14,25 |

A candidata passou o critério de drawdown e falhou o de retorno. O buy-and-hold bruto caiu em todos os pares neste período. O resultado médio agregado pondera cada trade por igual. A repetição do `ReplayBacktester` sobre as mesmas velas e os parâmetros fixados produziu resultados idênticos.

As séries de velas foram exportadas em CSV com as colunas `open_time_utc,open,high,low,close,volume,quote_volume`.

| Ficheiro | SHA-256 |
|---|---|
| Protocolo | `966e6f0e340fc5b641c99e6aaf6ddfbeb561ec066ce85873c0300f1eb6fb533b` |
| BTCUSDT | `702a13251173235f18f78a45e0228be9e2bda7e3ac8b8cf13af245f07f663c2a` |
| ETHUSDT | `7ed04f888125807590211006391f40562abeb7b5d0b2e99a2d41c5ef92a69415` |
| SOLUSDT | `7476dff447562631dc23e524d4f22ea7ccea95ea6b16bf2a031aefa2fc88912c` |

## EXP-009 — Afinação no treino e teste num segundo período histórico

### Diagnóstico do EXP-008

A candidata ganhou em 14 de 33 operações (42,42%). O ganho médio foi 24,08 USDT e a perda média foi 37,13 USDT. Os objetivos atingidos renderam 337,07 USDT líquidos. Os stops custaram 498,80 USDT e as saídas por cruzamento baixista custaram 206,60 USDT.

| Componente nas 33 operações | BTCUSDT | ETHUSDT | SOLUSDT | Total |
|---|---:|---:|---:|---:|
| P&L antes dos custos (USDT) | +24,82 | +3,04 | −30,30 | −2,44 |
| Comissões (USDT) | −84,98 | −90,87 | −68,08 | −243,93 |
| Slippage (USDT) | −42,49 | −45,43 | −34,04 | −121,96 |
| P&L líquido (USDT) | −102,65 | −133,26 | −132,42 | −368,33 |

A decomposição mantém as quantidades e os pontos de entrada e saída do replay, removendo dos preços executados o slippage modelado e contabilizando as comissões à parte. Mostra o efeito dos custos nas operações observadas. O teste de uma relação diferente entre objetivo e stop inclui os efeitos sobre sinais executados, duração e dimensionamento.

### Afinação

Os dois blocos de treino vão de 1 a 28 de junho e de 29 de junho a 26 de julho de 2026, com 2.688 velas de 15 minutos por par em cada bloco. O período reservado começa a 27 de julho e termina a 22 de agosto, inclusive, depois do treino e antes da primeira vela de 15 minutos em cache dos estudos anteriores. É uma validação histórica com separação cronológica, realizada depois do EXP-008.

A grelha tem 18 combinações de confirmação de 0 ou 1 vela, stop de 2/2,5/3 ATR e objetivo de 2/3/4 ATR. O critério de seleção é o maior retorno líquido médio entre os pares e blocos de treino, exigindo drawdown até 4,00% por par e bloco, pelo menos 24 operações no total e pelo menos uma operação em cada célula. Mantiveram-se EMA 9/21, filtro de regime baixista, comissão de 0,10% e slippage de 0,05% por execução. [Protocolo inicial](oos-long-only-tuning-2026-12-23.json)

Com 0,50% de risco por operação, as 18 configurações excederam o limite no treino e tiveram retorno médio negativo. O menor pior drawdown foi 5,22% e o maior retorno médio foi −3,03%, ambos na configuração 1 / 3 / 4. A segunda passagem usou 0,25% de risco por operação na mesma grelha. A extensão foi registada antes de voltar a correr o treino e antes de obter qualquer vela do período reservado. [Extensão do protocolo](oos-long-only-risk-extension-2026-12-23.json)

Com 0,25% de risco, 13 de 18 configurações cumpriram os critérios de drawdown e amostra no treino. A mais bem classificada usou uma vela de confirmação, stop de 3 ATR e objetivo de 4 ATR. Obteve −1,53% de retorno líquido médio, 2,66% de pior drawdown e 149 operações. A configuração foi congelada às `2026-12-23T23:45:50Z`, antes da aquisição das velas reservadas. [Seleção e classificação do treino](oos-long-only-selection-2026-12-23.json)

### Resultado fora da amostra

De 27 de julho a 22 de agosto de 2026, foram validadas 2.592 velas fechadas de 15 minutos por par, sem lacunas. Cada par começou com 10.000 USDT simulados. A tabela mostra a configuração escolhida no treino e o buy-and-hold bruto sobre as mesmas velas. [Velas Spot da Binance](https://github.com/binance/binance-spot-api-docs/blob/master/rest-api.md#klinecandlestick-data)

| Par | Retorno líquido | Drawdown máx. | Trades fechados | Resultado médio (USDT/trade) | Profit factor | Buy-and-hold bruto |
|---|---:|---:|---:|---:|---:|---:|
| BTCUSDT | −4,45% | 4,51% | 28 | −15,89 | 0,12 | +18,16% |
| ETHUSDT | −2,94% | 3,72% | 29 | −10,16 | 0,19 | +24,27% |
| SOLUSDT | −2,71% | 3,76% | 33 | −8,21 | 0,37 | +22,48% |

| Configuração | Risco por operação | Retorno líquido médio dos pares | Pior drawdown individual | Trades fechados | Resultado médio (USDT/trade) |
|---|---:|---:|---:|---:|---:|
| Candidata afinada (1 / 3 / 4) | 0,25% | −3,37% | 4,51% | 90 | −11,23 |
| Regras do EXP-008 (1 / 2,5 / 2) | 0,25% | −3,62% | 5,07% | 90 | −12,06 |
| Referência original (0 / 2 / 4) | 0,25% | −4,52% | 6,10% | 103 | −13,18 |
| EXP-008 com risco original (1 / 2,5 / 2) | 0,50% | −6,87% | 9,47% | 90 | −22,91 |

A candidata falhou os dois critérios fora da amostra. O BTCUSDT ultrapassou o limite de 4,00% de drawdown e o retorno líquido médio foi negativo. A candidata melhorou o retorno médio em 0,25 pontos percentuais face às regras do EXP-008 ao mesmo risco. Nas 90 operações de cada variante, a mudança nas regras reduziu os custos em 95,59 USDT e o resultado bruto piorou em 20,80 USDT. Na candidata, o P&L bruto foi −214,28 USDT e as comissões e o slippage somaram 796,06 USDT. O profit factor agregado foi 0,22 e o buy-and-hold bruto médio subiu 21,64%.

| Ficheiro | SHA-256 |
|---|---|
| Protocolo inicial | `3beff0616948cc526261157986f026eacc639e25798fdbe029e08d0d1fb85304` |
| Extensão do protocolo | `c797402b28c9c93f4f17b3c3840b2e3f168986208401dd5b7168d907ed6bf8cd` |
| Seleção congelada | `e0efcbe884dccb10bf106cfc45bc606586281cf6ae19c6863f8f298c04f09ab3` |
| Velas OOS de BTCUSDT | `7d6858c9418783d5c54705eff335dc685e1bad03805fc4447d304f08a3093703` |
| Velas OOS de ETHUSDT | `9925610009b38eb7b1c9b44f4ea53d4f88f33bc52f345bfad33a6a24e08e7ba1` |
| Velas OOS de SOLUSDT | `956992521e335b30ee4f280cb29c812fb58fe3bfcbb5c247236680c82f46574a` |

## EXP-023 — Cooldown após stop

Foram testados cooldowns de 48 e 96 candles após stop contra a referência 0, mantendo os mesmos pares, candles, janelas, custos, sizing e regras do EXP-022. No walk-forward e no OOS de agosto os três valores produziram exatamente 118 e 162 trades, respetivamente, com os mesmos retornos (`−7,54%` no walk-forward e `−3,64%` no OOS), expectancy, profit factor, drawdown e comissões. As candidatas foram rejeitadas: não criaram edge nem passaram o gate OOS. A implementação operacional permaneceu inalterada. Detalhes em [EXP-023](exp-023-stop-cooldown/resultado.md).

## EXP-024 — Limite superior de RSI para entradas long

Foram testados limites máximos de RSI long de 35 e 40 contra a referência 45, mantendo as mesmas janelas, pares, custos, sizing e gate OOS. As três variantes produziram exatamente 118 trades no walk-forward e 162 no OOS, com retornos de `−7,54%` e `−3,64%`, respetivamente. As candidatas foram rejeitadas e a configuração operacional permaneceu inalterada. Detalhes em [EXP-024](exp-024-rsi-long-cap/resultado.md).

## Estado de testes

Em 25 de dezembro de 2026, `mvn -q -Daether.syncContext.named.factory=rwlock-local test` terminou com `BUILD SUCCESS`. O lock Maven foi contornado pelo provedor `rwlock-local`; não foram registadas falhas de teste.

## EXP-026 — Saída temporal máxima

Foram testadas saídas após 24h e 48h contra a referência sem limite, mantendo as mesmas janelas, pares, custos, sizing e gate OOS. As três variantes produziram exatamente 118 trades no walk-forward e 162 no OOS, com retornos de `−7,54%` e `−3,64%`, respetivamente. Nenhuma posição acionou `TIME_EXIT`; as candidatas foram rejeitadas e a configuração operacional permaneceu inalterada. Detalhes em [EXP-026](exp-026-time-exit/resultado.md).

## EXP-027 — Trailing stop baseado em ATR

Foram testados trailing stops de 1,0 e 1,5 ATR contra a referência desativada. No OOS, produziram `−4,67%` e `−5,25%`, respetivamente, contra `−3,64%` da referência; expectancy e profit factor permaneceram negativos. Apesar da redução de drawdown da variante 1,0 ATR, ambas falharam o gate e foram rejeitadas. Detalhes em [EXP-027](exp-027-trailing-stop/resultado.md).

## EXP-028 — Distância máxima da entrada à EMA em ATR

Foram testados limites de 1,0 e 1,5 ATR à EMA rápida contra a referência sem limite. No OOS, produziram `−2,85%` e `−3,42%`, respetivamente, contra `−3,64%` da referência; ambas mantiveram expectancy negativa e profit factor abaixo de 1, pelo que foram rejeitadas. O filtro de investigação foi implementado como `abs(close − EMA) / ATR`; a configuração operacional permaneceu inalterada. Detalhes em [EXP-028](exp-028-ema-distance/resultado.md).

## EXP-029 — Filtro de volume relativo

Foram testados filtros de volume acima da média com máximos relativos de 2,0× e 3,0× contra a referência sem filtro. No OOS, produziram `−0,95%` e `−1,00%`, com expectancy negativa e profit factors de `0,683` e `0,765`; as candidatas foram rejeitadas. A configuração operacional permaneceu inalterada. Detalhes em [EXP-029](exp-029-relative-volume/resultado.md).

## EXP-030 — Filtro de força de tendência por ADX

Foram testados ADX mínimo de 20 e 25 contra a referência sem filtro, mantendo as mesmas janelas, pares, custos, sizing e gate OOS. As três variantes produziram exatamente 118 trades no walk-forward e 162 no OOS, com retornos de `−7,54%` e `−3,64%`, respetivamente. As candidatas foram rejeitadas e a configuração operacional permaneceu inalterada. Detalhes em [EXP-030](exp-030-adx-filter/resultado.md).

## EXP-031 — Filtro combinado de volume e distância à EMA

Foram comparados a referência, o volume 2,0×, a distância EMA 1,0 ATR e a combinação de ambos. No OOS, a combinação produziu `−0,59%`, expectancy `−2,02`, PF `0,696` e drawdown `2,55%`; apesar do drawdown dentro do limite, falhou os critérios de retorno, expectancy e PF. Foi rejeitada. Detalhes em [EXP-031](exp-031-confluence-filter/resultado.md).

## EXP-032 — Confirmação pela inclinação da EMA rápida

Foi testada a exigência de EMA 9 inclinada favoravelmente nos quatro candles anteriores. A candidata produziu exatamente os mesmos 97 trades no walk-forward e 127 no OOS que a referência, com OOS de `−2,51%`, expectancy `−1,98`, PF `0,717` e drawdown `6,62%`. Foi rejeitada e a configuração operacional permaneceu inalterada. Detalhes em [EXP-032](exp-032-ema-slope/resultado.md).

## EXP-033 — Filtro de regime de volatilidade

Foram testados limiares `ATR(14) / média ATR(14,50)` de 0,75 e 1,00. A variante 1,00 teve holdout agregado positivo, mas falhou no OOS reservado com `−2,10%`, expectancy `−4,78` e PF `0,389`; ambas foram rejeitadas. Detalhes em [EXP-033](exp-033-volatility-regime/resultado.md).

## EXP-025 — Limite inferior de RSI para entradas short

Foram testados limites mínimos de RSI short de 40 e 45 contra a referência 32, mantendo as mesmas janelas, pares, custos, sizing e gate OOS. As três variantes produziram exatamente 118 trades no walk-forward e 162 no OOS, com retornos de `−7,54%` e `−3,64%`, respetivamente. As candidatas foram rejeitadas e a configuração operacional permaneceu inalterada. Detalhes em [EXP-025](exp-025-rsi-short-floor/resultado.md).
