# EXP-051 — Filtro de alvo mínimo a 9× o custo

## Hipótese e algoritmo-alvo

O algoritmo mantém o replay DAY long+short com EMA 9/21, stop de 2 ATR e alvo de 4 ATR. Antes de abrir uma posição, exige que o alvo estimado cubra pelo menos `9×` o custo round-trip modelado; sinais abaixo desse limiar são ignorados. A referência mantém `minTargetCostMultiple = 2,0`.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024, os mesmos candles verificados do EXP-050.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidata: `minTargetCostMultiple = 9,0`; referência: `2,0`.
- Restantes parâmetros idênticos ao EXP-050: risco `0,25%`, fee `0,10%`, slippage `0,05%`, filtro RSI desativado, sem trailing/time exit, cooldown, pullback e espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover.
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
