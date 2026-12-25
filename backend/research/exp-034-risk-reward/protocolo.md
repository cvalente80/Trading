# EXP-034 — Geometria 1,5 ATR / 3 ATR

## Hipótese

Reduzir simultaneamente o stop e o alvo para `1,5 ATR` e `3 ATR` pode limitar perdas em reversões rápidas sem alterar a relação risco/retorno de 2:1, reduzindo drawdown e custo por operação.

## Protocolo congelado antes da medição

- Pares: `BTCUSDT`, `ETHUSDT`, `SOLUSDT`; candles `15m`; maio–agosto de 2024.
- Walk-forward: `50%` treino / `20%` validação / `30%` OOS, com agosto como holdout.
- Candidata: stop `1,5 ATR`, alvo `3 ATR`; referência: stop `2 ATR`, alvo `4 ATR`.
- Restantes parâmetros idênticos ao EXP-033: long + short, EMA 9/21, risco `0,25%`, fee `0,10%`, slippage `0,05%`, sem filtros adicionais, trailing/time exit, cooldown, pullback ou espaçamento.
- Métricas: retorno líquido, expectancy, profit factor, drawdown, trades, fees, sizing e turnover (notional executado estimado por `fees / fee`).
- Gate: OOS líquido positivo, expectancy positiva, profit factor acima de `1` e drawdown dentro de `4%`.

Se falhar, rejeitar a candidata e manter a configuração operacional inalterada.

## Integridade dos dados recuperados

Os candles foram recuperados de `/private/tmp/crypto-exp016-data.pUMXzB`. Os SHA-256 abaixo coincidiram com os ficheiros `.CHECKSUM`:

| Par/mês | SHA-256 |
|---|---|
| BTCUSDT 2024-05 | `b093a42ba168fbdb34365067a3e0fa714a8856840a9abd12188378b6e54eddb2` |
| BTCUSDT 2024-06 | `41e0e7ecf5087b343daa183d2cf9a0f5e33e1f279a1d529e39845223999be0f1` |
| BTCUSDT 2024-07 | `cd60b795c1cf5b33e6899b474152a89e0f07953a6dabb9514a3269274ad390d4` |
| BTCUSDT 2024-08 | `44e084e916a4c661b2177741d71438916388c0d34554f63cb147973aac13b094` |
| ETHUSDT 2024-05 | `606e908fe6de46f3bc2e950434093be686fefaf24946d59a897ddc7a48c2b1f3` |
| ETHUSDT 2024-06 | `7a79f1af25487217a1b187163a98e2df10c27b4ea2050bddf0199138feae3613` |
| ETHUSDT 2024-07 | `9158fc53f283c3c467a411fb4a12d235fe53225904b6c75ac4bcb237cdea364c` |
| ETHUSDT 2024-08 | `d69a001670428e83a8dea90d5fb7bacbcd777410e98293318674e0aa90a5daac` |
| SOLUSDT 2024-05 | `89d53b2133d32ea5ad4b19deb4ca65305114aaa97d0e0ab72e6526dc1ce146f2` |
| SOLUSDT 2024-06 | `8b586977e7a726331b4f5388899cfb0ed93ba3aa5b12ebb4d6b8fb63bb11ff42` |
| SOLUSDT 2024-07 | `6fc3080ad2e5290f34e5a449b10c0cf955d3ae5b894025ddb746fcbfd8ebf34b` |
| SOLUSDT 2024-08 | `750343d9175010804ffcfbbc545cb3a31819d4853821797f5a7b2f76f49706ad` |
