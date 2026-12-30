# 1. Two Sum

[LeetCode](https://leetcode.com/problems/two-sum/) · Easy · Hash map

## Problema

Achar os índices de dois elementos diferentes do array cuja soma seja `target`. Sempre existe exatamente uma resposta, em qualquer ordem.

| Entrada | Saída |
|---|---|
| `nums = [2,7,11,15]`, `target = 9` | `[0,1]` |
| `nums = [3,3]`, `target = 6` | `[0,1]` |

## Ideia

**Força bruta:** para cada elemento, testar a soma com todos os que vêm depois dele.

**Otimizada:** percorrer o array uma vez, guardando em um `HashMap` cada número já visto e o seu índice. Para cada número, procurar no mapa quanto falta para chegar em `target`. O número só entra no mapa depois da busca, então nunca soma com ele mesmo.

## Complexidade

| Versão | Tempo | Espaço |
|---|---|---|
| Força bruta | O(n²) | O(1) |
| Otimizada | O(n) | O(n) |
