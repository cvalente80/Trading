# Estado congelado — teste mínimo backtest/PAPER

Data: 2026-11-25

Este ponto congela o estado experimental atual antes de novas alterações arquiteturais.

- Ordens reais: desativadas (`PAPER`, `real-orders-enabled=false`)
- Estratégias e scheduler: não alterados neste passo
- Escopo deste passo: um único trade determinístico comparando entrada, stop, fee e equity
- Alterações futuras devem começar por este teste e preservar o seu resultado
