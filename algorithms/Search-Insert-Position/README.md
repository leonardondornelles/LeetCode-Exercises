# 35. Search Insert Position

[LeetCode](https://leetcode.com/problems/search-insert-position/) · Easy · Busca binária

## Problema

Em um array ordenado e sem repetição, devolver o índice de `target` ou, se ele não existir, o índice onde deveria ser inserido. Tem que ser em O(log n).

| Entrada | Saída |
|---|---|
| `nums = [1,3,5,6]`, `target = 5` | `2` |
| `nums = [1,3,5,6]`, `target = 2` | `1` |
| `nums = [1,3,5,6]`, `target = 7` | `4` |

## Ideia

Busca binária comum. Quando o laço termina sem achar, tudo à esquerda de `esq` é menor que `target` e tudo de `esq` em diante é maior. Por isso `esq` já é a posição de inserção.

## Complexidade

- **Tempo:** O(log n), o intervalo cai pela metade a cada passo.
- **Espaço:** O(1).
