# EXP-031 — Filtro combinado de volume e distância à EMA

## Hipótese

Exigir simultaneamente volume acima da média, limitado a `2,0×`, e distância máxima de `1,0 ATR` à EMA rápida pode eliminar sinais tardios e pouco sustentados melhor do que cada filtro isolado.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Comparações: referência sem filtros; volume `2,0×` isolado; distância `1,0 ATR` isolada; combinação dos dois.
- Restantes parâmetros idênticos ao EXP-030: long + short, EMA 9/21, stop `2 ATR`, alvo `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, sem trailing/time exit, cooldown `0`, sem pullback e sem espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover.
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
