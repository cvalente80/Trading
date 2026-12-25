# EXP-016 · Resultado do stop no break-even após +1 ATR

**Decisão: rejeitar o break-even e manter o EXP-013 como referência.** O stop movido para o preço de entrada reduziu as perdas em algumas operações, mas também eliminou objetivos e aumentou a frequência de saídas sem gerar expectativa positiva. O efeito não passou o critério principal nas duas amostras.

As duas variantes usaram pullback DAY, confirmação de uma vela, intervalo mínimo de 96 velas por ativo e direção, objetivo/custo de 2×, stop inicial de 2,5 ATR, risco de 0,25%, fee de 0,10% e slippage de 0,05%. Foram usados os mesmos dados spot Binance de BTCUSDT, ETHUSDT e SOLUSDT. As células walk-forward de maio, junho e julho de 2024 usam apenas a partição de teste; agosto de 2024 é o OOS final reservado.

| Amostra | Estratégia | Operações | Retorno líquido médio | Expectativa (USDT/op.) | Profit factor | Drawdown médio reportado | Comissões (USDT) | Ativações | Saídas break-even |
|---|---|---:|---:|---:|---:|---:|---:|---:|---:|
| Walk-forward | EXP-013 | 83 | −0,18% | −1,97 | 0,622 | 0,58% | 153,10 | 0 | 0 |
| Walk-forward | Break-even +1 ATR | 83 | −0,27% | −2,91 | 0,421 | 0,63% | 153,14 | 37 | 21 |
| Agosto OOS | EXP-013 | 103 | −1,05% | −3,06 | 0,479 | 1,51% | 162,66 | 0 | 0 |
| Agosto OOS | Break-even +1 ATR | 103 | −0,98% | −2,85 | 0,407 | 1,54% | 162,65 | 56 | 33 |

No walk-forward, a candidata piorou retorno, expectancy e profit factor. No OOS, melhorou marginalmente o retorno médio e a expectancy, mas piorou o profit factor, continuou com expectancy negativa e não mostrou vantagem consistente. O número de operações e o drawdown ficaram praticamente iguais; portanto, o break-even não resolve a fonte da perda.

O backend passou a suíte Maven depois da implementação. Os resultados foram reproduzidos com o programa `Exp016.java`; os dados não ficam no repositório e os ZIP usados foram:

| Arquivo | SHA-256 |
|---|---|
| BTCUSDT-15m-2024-05.zip | `b093a42ba168fbdb34365067a3e0fa714a8856840a9abd12188378b6e54eddb2` |
| BTCUSDT-15m-2024-06.zip | `41e0e7ecf5087b343daa183d2cf9a0f5e33e1f279a1d529e39845223999be0f1` |
| BTCUSDT-15m-2024-07.zip | `cd60b795c1cf5b33e6899b474152a89e0f07953a6dabb9514a3269274ad390d4` |
| BTCUSDT-15m-2024-08.zip | `44e084e916a4c661b2177741d71438916388c0d34554f63cb147973aac13b094` |
| ETHUSDT-15m-2024-05.zip | `606e908fe6de46f3bc2e950434093be686fefaf24946d59a897ddc7a48c2b1f3` |
| ETHUSDT-15m-2024-06.zip | `7a79f1af25487217a1b187163a98e2df10c27b4ea2050bddf0199138feae3613` |
| ETHUSDT-15m-2024-07.zip | `9158fc53f283c3c467a411fb4a12d235fe53225904b6c75ac4bcb237cdea364` |
| ETHUSDT-15m-2024-08.zip | `d69a001670428e83a8dea90d5fb7bacbcd777410e98293318674e0aa90a5daac` |
| SOLUSDT-15m-2024-05.zip | `89d53b2133d32ea5ad4b19deb4ca65305114aaa97d0e0ab72e6526dc1ce146f2` |
| SOLUSDT-15m-2024-06.zip | `8b586977e7a726331b4f5388899cfb0ed93ba3aa5b12ebb4d6b8fb63bb11ff42` |
| SOLUSDT-15m-2024-07.zip | `6fc3080ad2d5290f34e5a449b10c0cf955d3ae5b894025ddb746fcbfd8ebf34b` |
| SOLUSDT-15m-2024-08.zip | `750343d9175010804ffcfbbc545cb3a31819d4853821797f5a7b2f76f49706ad` |
