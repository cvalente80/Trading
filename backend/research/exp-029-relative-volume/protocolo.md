# EXP-029 — Filtro de volume relativo

## Hipótese

Exigir volume acima da média e limitar picos extremos a `2,0×` ou `3,0×` da média pode eliminar entradas pouco sustentadas ou anómalas. A referência mantém o filtro de volume desativado.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidatas: filtro de volume ativo com máximo relativo `2,0×` e `3,0×`; referência sem filtro.
- Restantes parâmetros idênticos ao EXP-028: long + short, EMA 9/21, stop `2 ATR`, alvo `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, sem trailing/time exit, cooldown `0`, sem pullback e sem espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover.
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
