# Encerramento da família `minTargetCostMultiple`

A família foi encerrada após EXP-047–EXP-051. Nenhuma variante passou o gate OOS; aumentar o limiar apenas reduziu frequência, fees e drawdown.

## Decomposição diagnóstica

A decomposição usa os mesmos candles de maio–agosto de 2024, o mesmo walk-forward 50/20/30, a mesma execução, sizing, fees e slippage. `WF` agrega maio–julho e `OOS` é agosto. A direção vem do sinal efetivamente executado; o regime é o regime de entrada registado pelo motor.

| Múltiplo | Amostra | Símbolo | Trades | P&L líquido agregado |
|---:|---|---|---:|---:|
| 2× | OOS | BTCUSDT | 52 | −213,95 |
| 2× | OOS | ETHUSDT | 49 | −25,61 |
| 2× | OOS | SOLUSDT | 61 | −122,67 |
| 8× | OOS | BTCUSDT | 6 | −7,42 |
| 8× | OOS | ETHUSDT | 5 | +9,72 |
| 8× | OOS | SOLUSDT | 26 | −23,32 |
| 9× | OOS | BTCUSDT | 4 | +8,18 |
| 9× | OOS | ETHUSDT | 3 | −29,09 |
| 9× | OOS | SOLUSDT | 21 | −12,28 |

Na referência 2×, long e short foram ambos negativos no OOS: `−241,29` e `−120,94`. Em 8×/9×, os shorts ficaram ligeiramente positivos no OOS (`+12,26` / `+2,50`), mas com amostras pequenas; os longs continuaram negativos (`−33,28` / `−35,69`). O regime bullish foi negativo em todas as variantes OOS; o regime bearish/neutral só ficou marginalmente positivo nas variantes filtradas.

Por tipo de saída na referência OOS: targets contribuíram `+734,81`, mas stops (`−593,39`), cruzamentos (`−441,59`) e stops na vela de entrada (`−62,06`) produziram perda líquida. A decomposição completa por símbolo, direção, saída e regime está em `decompose-target-cost/summary.csv`; os trades atómicos estão em `decompose-target-cost/trades.csv`.

## Decisão

Não será definido ainda um EXP-052. A próxima hipótese deve ser escolhida depois de uma revisão estrutural da entrada/saída, com atenção especial a cruzamentos bearish, assimetria long/short e validade do regime. A configuração operacional permanece inalterada.
