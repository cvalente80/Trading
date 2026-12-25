# EXP-022 — Filtro mínimo de alvo face aos custos

## Hipótese

Exigir um alvo mínimo de `1,5×` o custo round-trip, em vez de `2×`, pode recuperar operações válidas sem aumentar demasiado o turnover. A referência comparável mantém `2×`.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`.
- Estratégia: `DAY`, candles de `15m`.
- Dados: os mesmos CSV mensais usados no EXP-021, maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com a mesma seleção da janela OOS congelada do estudo anterior.
- Holdout: agosto de 2024; não será usado para escolher o parâmetro.
- Candidatas: `minTargetCostMultiple = 1.0`, `1.5`, `2.0`.
- Restantes parâmetros: idênticos ao EXP-021, incluindo risco `0,25%`, fee `0,10%`, slippage `0,05%`, long + short, stop `2 ATR`, alvo `4 ATR`, pullback desativado e sem espaçamento.
- Métricas obrigatórias: retorno líquido, expectancy, profit factor, drawdown, trades, fees, slippage, sizing e turnover.
- Gate de promoção: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro do gate de `4%`.

Nenhuma alteração operacional será promovida com base neste ensaio. Se o OOS falhar, a candidata será rejeitada e a configuração de produção permanecerá inalterada.
