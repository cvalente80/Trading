---
name: crypto-trading-research
description: Continue the crypto-trading-lab research without reloading the full conversation; use the project experiment log, frozen protocols, and OOS gates.
---

# Crypto trading research

Use this skill when continuing strategy research in `crypto-trading-lab-v0.5`.

## First read only

1. `backend/research/experiment-log.md`
2. The latest `backend/research/exp-*/resultado.md` and `protocolo.md`
3. `git status --short` and the relevant code diff

Do not reread the entire repository or the full chat unless the task needs it.

## Research rules

- Treat all results as simulations; never place real orders.
- Preserve existing local changes. Do not reset or overwrite unrelated work.
- Register a new hypothesis and its protocol before measuring it.
- Keep the same walk-forward and OOS periods unless the user explicitly changes them.
- Include fees, slippage, position sizing, turnover, drawdown, expectancy, and profit factor.
- Compare against the frozen reference on identical candles and identical execution rules.
- A candidate is not promotable unless OOS net return is positive, expectancy is positive, profit factor is above 1, and drawdown remains within the project's gate.
- If OOS is not positive, record the rejection and keep the production configuration unchanged.
- Never select a candidate solely because it is less negative than the reference.

## Token-saving workflow

- Use `rg` to locate the latest experiment and relevant flags.
- Aggregate CSV results with `awk` instead of loading every row into the conversation.
- Show only aggregate metrics and the small set of rows needed to diagnose a result.
- Keep generated historical data outside the repository when possible.
- Run the focused experiment and the Maven tests; report blockers plainly.

## Handoff

At the end, update `backend/research/experiment-log.md` and add the experiment result under `backend/research/exp-NNN-*/resultado.md`. State explicitly whether the candidate was promoted or rejected.
