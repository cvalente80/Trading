# EXP-054 — Breakout Donchian com saída estrutural

## Estado

Protocolo registado e congelado antes da execução. Nenhum replay foi executado neste passo.

## Hipótese

A estratégia EMA 9/21 perdeu de forma consistente em várias janelas. Esta experiência testa uma arquitetura diferente: entrada por rompimento de canal Donchian, em vez de cruzamento de médias, para verificar se existe edge de continuação após expansão de preço.

## Dados e períodos congelados

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`.
- Timeframe: `15m`.
- Candles: os mesmos candles verificados usados nos EXP-050–053, maio a agosto de 2024.
- Walk-forward: janelas contíguas com `50%` treino, `20%` validação e `30%` OOS.
- Holdout OOS: agosto de 2024.
- Indicadores usam apenas candles fechados até à vela de sinal; a entrada ocorre na abertura da vela seguinte.

## Regras da candidata

- Canal Donchian de entrada: `20` candles anteriores, excluindo a vela de sinal.
- Entrada long: o high da vela de sinal rompe estritamente acima da máxima do canal de 20 candles e a vela fecha acima da máxima anterior do canal.
- Entrada short: o low da vela de sinal rompe estritamente abaixo da mínima do canal de 20 candles e a vela fecha abaixo da mínima anterior do canal.
- Se uma vela cumprir simultaneamente as condições long e short, não há entrada nessa vela.
- Apenas uma posição aberta por par/sleeve; não há pyramiding.
- Stop inicial: `2 ATR(14)` a partir do preço de entrada.
- Alvo inicial: `4 ATR(14)` a partir do preço de entrada.
- O ATR é calculado na vela de sinal e fica congelado durante a posição.
- Não há saída por cruzamento EMA, trailing stop, break-even, time exit, cooldown, pullback ou filtro adicional de RSI/volume.
- A posição é encerrada no fim do último candle do período, usando a regra de execução de saída a mercado já existente.

## Execução e regras intrabar congeladas

- Sinal confirmado no fecho da vela `t`; fill na abertura da vela `t+1`.
- Long: entrada na abertura de `t+1` com slippage de `+0,05%`; short com slippage de `−0,05%`.
- Long: stop abaixo da entrada e alvo acima; short: stop acima e alvo abaixo.
- Se stop e alvo forem tocados na mesma vela, o stop tem prioridade.
- Gaps adversos executam ao preço disponível da abertura, com o slippage aplicável.
- Um stop/target tocado na vela de entrada é executado nessa própria vela, com prioridade do stop.
- Não são permitidas decisões com informação do fecho da vela em curso.

## Custos, sizing e referência

- Capital simulado: `10.000 USDT` por par.
- Risco planeado: `0,25%` do equity por operação.
- Fee: `0,10%` por execução, na entrada e na saída.
- Slippage: `0,05%` por execução.
- Sizing limitado pelo risco até ao stop e pelo cash disponível.
- Referência congelada: baseline EMA 9/21 long+short, confirmação `0`, stop `2 ATR`, target `4 ATR`, com a execução, custos e sizing do protocolo comum.

## Métricas e gate OOS

Registar para candidata e referência: retorno líquido, expectancy média, profit factor, drawdown máximo, trades, fees, turnover estimado, win rate, duração média e resultados por par.

A candidata só passa se, no OOS agregado e sem seleção retroativa:

1. retorno líquido for positivo;
2. expectancy for positiva;
3. profit factor for superior a `1`;
4. drawdown máximo por par permanecer até `4%`.

Se falhar qualquer critério, a candidata é rejeitada e a configuração operacional permanece inalterada.

## Integridade do estudo

O protocolo deve ser executado sem alterar os candles, períodos, execução, fees, slippage, sizing ou gate após a medição. Os resultados brutos devem ser guardados em `results.csv` e o resultado agregado em `resultado.md`.
