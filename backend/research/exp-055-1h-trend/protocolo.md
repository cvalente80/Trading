# EXP-055 — Tendência em 1h a partir dos candles de 15m

## Estado

Protocolo registado e congelado antes da execução. Nenhum replay foi executado neste passo.

## Hipótese

Os resultados negativos em 15m podem estar dominados por ruído microestrutural, excesso de turnover e custos. Esta experiência muda apenas o horizonte operacional para `1h`, agregando deterministicamente os mesmos candles Spot de `15m`.

## Agregação dos candles

- Fonte: exatamente os candles verificados usados nos EXP-050–054.
- Timezone: UTC.
- Cada candle de 1h é formado por quatro candles consecutivos de 15m com o mesmo início de hora UTC.
- `open`: open do primeiro candle de 15m.
- `high`: máximo dos quatro highs.
- `low`: mínimo dos quatro lows.
- `close`: close do quarto candle.
- `volume`: soma dos quatro volumes.
- `quote_volume`: soma dos quatro quote volumes.
- Um candle de 1h só é criado se os quatro candles de 15m existirem, forem contíguos e estiverem fechados.
- Grupos incompletos, duplicados ou com lacunas são rejeitados; não há preenchimento, interpolação ou forward-fill.
- A agregação é feita antes de calcular qualquer indicador.

## Dados e períodos congelados

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`.
- Timeframe operacional: `1h`.
- Período: os mesmos limites UTC de maio a agosto de 2024 usados nos estudos anteriores.
- Walk-forward: janelas contíguas com `50%` treino, `20%` validação e `30%` OOS.
- Holdout OOS: agosto de 2024.
- Indicadores usam apenas candles 1h fechados até à vela de sinal; a entrada ocorre na abertura da vela 1h seguinte.

## Regras da candidata

- EMA rápida: `20` candles de 1h.
- EMA lenta: `50` candles de 1h.
- Entrada long: cruzamento confirmado da EMA 20 acima da EMA 50 na vela de sinal.
- Entrada short: cruzamento confirmado da EMA 20 abaixo da EMA 50 na vela de sinal.
- Uma posição por par/sleeve; sem pyramiding.
- Stop inicial: `2 ATR(14)` a partir do preço de entrada.
- Alvo inicial: `4 ATR(14)` a partir do preço de entrada.
- O ATR(14) é calculado na vela de sinal e congelado durante a posição.
- Não há saída por cruzamento após a entrada, trailing stop, break-even, time exit, cooldown, pullback, RSI ou filtro de volume.
- A posição é encerrada no fim do último candle 1h do período pela regra de saída a mercado.

## Regras intrabar e execução

- Sinal confirmado no fecho da vela 1h `t`; fill na abertura de `t+1`.
- Entrada long: abertura de `t+1` com slippage de `+0,05%`.
- Entrada short: abertura de `t+1` com slippage de `−0,05%`.
- Stop e alvo são avaliados pela high/low da vela 1h.
- Se stop e alvo forem tocados na mesma vela, o stop tem prioridade.
- Gaps adversos executam ao preço disponível da abertura, com o slippage aplicável.
- Um stop/target tocado na vela de entrada é executado nessa própria vela, com prioridade do stop.
- Nenhuma decisão usa o close da vela em curso.

## Custos, sizing e referência

- Capital simulado: `10.000 USDT` por par.
- Risco planeado: `0,25%` do equity por operação.
- Fee: `0,10%` por execução, na entrada e na saída.
- Slippage: `0,05%` por execução.
- Sizing limitado pelo risco até ao stop e pelo cash disponível.
- Referência principal: baseline fixo do projeto em `15m`, EMA `9/21`, long+short, confirmação `0`, stop `2 ATR`, target `4 ATR`, com a execução, custos e sizing do protocolo comum.

## Métricas e gate OOS

Registar para candidata e referência: retorno líquido, expectancy média, profit factor, drawdown máximo, trades, fees, turnover estimado, win rate, duração média e resultados por par.

A candidata só passa se, no OOS agregado e sem seleção retroativa:

1. retorno líquido for positivo;
2. expectancy for positiva;
3. profit factor for superior a `1`;
4. drawdown máximo por par permanecer até `4%`.

Se falhar qualquer critério, a candidata é rejeitada e a configuração operacional permanece inalterada.

## Integridade do estudo

Todos os parâmetros, candles agregados e regras ficam congelados antes da medição. Os candles 1h agregados, os checksums e os resultados brutos devem ser guardados com o replay; o resultado agregado deve ser registado em `resultado.md`.
