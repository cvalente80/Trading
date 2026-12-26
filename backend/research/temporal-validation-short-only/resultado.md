# Validação temporal adicional — short-only sem cruzamento

**Decisão: não confirmar promoção.**

A variante congelada do EXP-053 foi reaplicada em quatro janelas mensais independentes, sem alterar parâmetros. O resultado agregado foi negativo:

| Variante | Trades | Retorno agregado | Expectancy média | PF médio | DD máx. | Fees |
|---|---:|---:|---:|---:|---:|---:|
| Referência long+short | 478 | −12,72% | −2,82 | 0,709 | 3,73% | 1.277,75 |
| Candidata short-only | 239 | −5,08% | −2,25 | 0,788 | 3,73% | 649,78 |

Por mês, a candidata foi negativa em maio (`−3,50%` agregado), junho (`−1,44%`), julho (`−0,99%`) e agosto (`+0,86%`). No nível de par/mês, apenas SOL em junho e ETH/SOL em agosto foram positivos; BTC foi negativo nos quatro meses.

Esta validação falha o gate agregado de retorno, expectancy e PF. O resultado confirma que o `+0,86%` do EXP-053 não é consistente quando os meses são tratados como janelas temporais independentes. A variante não deve ser promovida.

Os dados brutos estão em `results.csv`.
