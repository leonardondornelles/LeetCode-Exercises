# 1. Two Sum

[LeetCode](https://leetcode.com/problems/two-sum/) · Easy · Força bruta

## Problema

Achar os índices de dois elementos diferentes do array cuja soma seja `target`. Sempre existe exatamente uma resposta, em qualquer ordem.

| Entrada | Saída |
|---|---|
| `nums = [2,7,11,15]`, `target = 9` | `[0,1]` |
| `nums = [3,3]`, `target = 6` | `[0,1]` |

## Ideia

Para cada elemento, testar a soma com todos os que vêm depois dele. Começar o segundo laço em `i + 1` evita repetir pares e usar o mesmo elemento duas vezes.

## Complexidade

- **Tempo:** O(n²), pois no pior caso testa todos os pares.
- **Espaço:** O(1).

## Para melhorar

- [ ] Resolver em O(n) com um `HashMap` dos números já vistos.
