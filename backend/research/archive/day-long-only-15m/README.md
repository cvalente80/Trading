# Arquivo da estratégia DAY long-only de 15 minutos

**Estado** · Arquivada em 23 de dezembro de 2026. Foi encerrada a investigação desta variante EMA 9/21 para uso com capital real. O laboratório funciona em modo `PAPER`, com ordens reais desativadas.

## O que testámos

Simulámos a estratégia Spot em BTCUSDT, ETHUSDT e SOLUSDT, com velas fechadas de 15 minutos. Os primeiros estudos walk-forward testaram diferentes confirmações de entrada, stops, objetivos, filtros e variantes long+short. A primeira candidata long-only com uma vela de confirmação, stop de 2,5 ATR e objetivo de 2 ATR teve um retorno agregado fora da amostra de −9,07%. Esse valor soma os retornos das células do estudo. Os dois testes abaixo usam a média simples dos retornos dos três pares. [Comparativo dos estudos iniciais](../../final-comparative-report.md)

| Experiência | Período fora da amostra (UTC) | Configuração candidata | Retorno líquido médio | Pior drawdown individual | Operações fechadas |
|---|---|---|---:|---:|---:|
| EXP-008 | 26 nov. a 22 dez. 2026 | 1 vela, stop 2,5 ATR, objetivo 2 ATR, risco 0,50% | −1,23% | 2,36% | 33 |
| EXP-009 | 27 jul. a 22 ago. 2026 | 1 vela, stop 3 ATR, objetivo 4 ATR, risco 0,25% | −3,37% | 4,51% | 90 |

No EXP-009, a afinação usou apenas os dois blocos de treino de 1 de junho a 26 de julho de 2026. As 18 combinações com risco de 0,50% excederam o limite de drawdown no treino. Com risco de 0,25%, a melhor combinação elegível ainda teve retorno médio de −1,53% no treino. O período reservado e o limite de 4,00% por par foram definidos antes de carregar as velas. A configuração selecionada foi congelada antes de abrir o período reservado. [Protocolo inicial](../../oos-long-only-tuning-2026-12-23.json) · [Extensão para risco de 0,25%](../../oos-long-only-risk-extension-2026-12-23.json) · [Seleção congelada](../../oos-long-only-selection-2026-12-23.json)

## Porque não avançámos para capital real

- **Retorno negativo nos dois testes fora da amostra.** O EXP-008 perdeu 2,44 USDT antes dos custos e 368,33 USDT líquidos nas mesmas 33 operações. A comissão de 0,10% e o slippage de 0,05% por execução explicaram a maior parte da perda. Os ganhos foram menos frequentes e menores, em média, do que as perdas. [Diagnóstico das operações](../../experiment-log.md)
- **A afinação falhou os dois critérios de aprovação.** No EXP-009, o retorno líquido médio continuou negativo e o BTCUSDT chegou a 4,51% de drawdown, acima do limite de 4,00%. A nova configuração ganhou 0,25 pontos percentuais face às regras anteriores ao mesmo risco. Ainda perdeu 214,28 USDT antes dos custos, somando as operações dos três pares. [Resultados e referências](../../experiment-log.md)

## Motor e relatórios preservados

O motor de replay e a política de cruzamento continuam no código-fonte. Os dois testes usaram a revisão `86608dd47bbafbad1747660fc417c137b1a09560`. O diário conserva as métricas por par, as comparações, os protocolos e os hashes das séries usadas. [ReplayBacktester](../../../src/main/java/dev/cvalente/trading/research/ReplayBacktester.java) · [Política de cruzamento](../../../src/main/java/dev/cvalente/trading/strategy/CrossoverSignalPolicy.java) · [Diário de experiências](../../experiment-log.md) · [Protocolo do EXP-008](../../oos-long-only-2026-12-23.json)

Os relatórios detalhados foram guardados em JSON comprimido. Os ficheiros fora da amostra incluem os trades, os custos, a curva de capital e a exposição por vela.

- [EXP-008 · Resultados fora da amostra](exp-008-out-of-sample.json.gz)
- [EXP-009 · Treino com risco de 0,50%](exp-009-treino-risco-050.json.gz)
- [EXP-009 · Treino com risco de 0,25%](exp-009-treino-risco-025.json.gz)
- [EXP-009 · Resultados fora da amostra](exp-009-out-of-sample.json.gz)
