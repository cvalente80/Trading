# EXP-050 — Filtro de alvo mínimo a 8× o custo

## Hipótese e algoritmo-alvo

O algoritmo mantém o replay DAY long+short com EMA 9/21, stop de 2 ATR e alvo de 4 ATR. Antes de abrir uma posição, exige que o alvo estimado cubra pelo menos `8×` o custo round-trip modelado; sinais abaixo desse limiar são ignorados. O objetivo é reduzir operações sem margem suficiente para fees e slippage e obter retorno OOS líquido positivo com expectancy positiva, PF acima de 1 e drawdown até 4%.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidata: `minTargetCostMultiple = 8,0`; referência: `2,0`.
- Restantes parâmetros idênticos ao EXP-049: risco `0,25%`, fee `0,10%`, slippage `0,05%`, filtro RSI desativado, sem trailing/time exit, cooldown, pullback e espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover.
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
