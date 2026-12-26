# EXP-056 — Seleção cross-sectional entre BTCUSDT, ETHUSDT e SOLUSDT

## Estado

Protocolo registado e congelado antes da execução. Nenhum replay foi executado nesta etapa.

## Hipótese

O problema pode estar em aplicar o mesmo sinal independentemente a todos os ativos. A candidata seleciona os ativos relativamente mais fortes e mais fracos dentro do universo fixo, concentrando a exposição nos rankings extremos em vez de abrir posições redundantes nos três pares.

## Dados e calendário

- Universo fixo: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`.
- Candles: os mesmos candles verificados de `15m` usados nos EXP-050–055.
- Período: maio–agosto de 2024, com agosto como OOS holdout.
- Walk-forward: janelas contíguas com `50%` treino, `20%` validação e `30%` OOS.
- Todas as decisões usam apenas candles fechados até ao candle de decisão.

## Ranking congelado

- Janela de ranking: `20` candles de 15m.
- Retorno de ranking: `close_t / close_{t-20} - 1`.
- O ranking é calculado no fecho de cada candle de decisão.
- Maior retorno de 20 candles é o ativo long candidato.
- Menor retorno de 20 candles é o ativo short candidato.
- O ativo central não recebe posição.

## Rebalanceamento e rotação

- Frequência de rebalanceamento: a cada `4` candles de 15m, alinhada às horas UTC (`minute == 0`).
- No primeiro rebalanceamento, o ranking é calculado somente após existirem 20 candles fechados para todos os pares.
- Em cada rebalanceamento, posições abertas são mantidas; não há rotação automática apenas porque o ranking mudou.
- Um novo ativo só pode ser aberto quando o sleeve correspondente estiver livre.
- Se o ativo atualmente detido deixar de ser o extremo correspondente, a posição é encerrada na abertura do próximo candle de decisão e o novo extremo pode ser aberto nessa mesma abertura, sujeito às regras intrabar.
- Não há pyramiding nem posições duplicadas no mesmo par.

## Desempates

- Empate no ranking long: `BTCUSDT` vence `ETHUSDT`, que vence `SOLUSDT`.
- Empate no ranking short: `SOLUSDT` vence `ETHUSDT`, que vence `BTCUSDT`.
- Se os três retornos forem exatamente iguais, não há nova entrada nem rotação.
- Um par não pode ser simultaneamente long e short; se a ordenação produzir conflito, não há operação nesse rebalanceamento.

## Sizing, exposição e execução

- Capital simulado: `10.000 USDT` por conjunto cross-sectional.
- Risco por posição: `0,25%` do equity do conjunto.
- Exposição máxima: uma posição long e uma posição short, no máximo duas posições simultâneas.
- Risco máximo planeado simultâneo: `0,50%`.
- Fee: `0,10%` por execução.
- Slippage: `0,05%` por execução.
- Entradas e rotações: execução na abertura do candle seguinte ao rebalanceamento, com slippage direcional.
- Stop: `2 ATR(14)` a partir do preço de entrada.
- Alvo: `4 ATR` a partir do preço de entrada.
- O ATR é calculado no candle de entrada e fica congelado durante a posição.
- Se stop e alvo forem tocados na mesma vela, o stop tem prioridade.
- Gaps adversos executam ao preço disponível da abertura com o slippage aplicável.
- Não há trailing, break-even, time exit, EMA exit, RSI, volume ou filtro adicional.
- Posições abertas no fim do período são encerradas pela regra de saída a mercado do último candle.

## Referência congelada

A referência é o baseline independente long+short do projeto, aplicado aos mesmos três pares e ao mesmo capital agregado: EMA `9/21` em `15m`, confirmação `0`, stop `2 ATR`, alvo `4 ATR`, risco `0,25%` por operação, fee `0,10%` e slippage `0,05%`.

## Métricas e gate OOS

Registar para candidata e referência: retorno líquido agregado, retorno por par, expectancy, profit factor, drawdown máximo, trades, fees, turnover, exposição média e máxima, posições simultâneas e resultados por sleeve long/short.

A candidata só passa se, no OOS agregado e sem seleção retroativa:

1. retorno líquido for positivo;
2. expectancy for positiva;
3. profit factor for superior a `1`;
4. drawdown máximo permanecer até `4%`.

Se falhar qualquer critério, rejeitar a candidata e manter a configuração operacional inalterada.

## Integridade

O protocolo, os candles e o universo ficam congelados antes da medição. O desempate, o calendário de rebalanceamento, os limites de exposição e o tratamento de rotação não podem ser alterados após observar resultados. Os resultados brutos devem ser guardados em `results.csv` e o agregado em `resultado.md`.
