# EXP-035 — Banda RSI neutra ativa

## Hipótese

Ativar uma banda RSI neutra nas entradas — RSI(14) entre `35` e `50` para long e entre `50` e `65` para short — pode evitar entradas em extremos de momentum, mantendo sinais com espaço para continuação.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidata: filtro RSI ativo, long `35 <= RSI(14) <= 50`, short `50 <= RSI(14) <= 65`; referência: filtro RSI desativado.
- Restantes parâmetros idênticos ao EXP-033: long + short, EMA 9/21, stop `2 ATR`, alvo `4 ATR`, risco `0,25%`, fee `0,10%`, slippage `0,05%`, sem trailing/time exit, cooldown `0`, sem pullback e sem espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover (notional executado estimado por `fees / fee`).
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.
