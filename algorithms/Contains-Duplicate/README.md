# 217. Contains Duplicate

[LeetCode](https://leetcode.com/problems/contains-duplicate/) · Easy · Hash set

## Problema

Dizer se algum valor aparece pelo menos duas vezes no array.

| Entrada | Saída |
|---|---|
| `nums = [1,2,3,1]` | `true` |
| `nums = [1,2,3,4]` | `false` |

## Ideia

Colocar todos os números em um `HashSet`, que não guarda repetidos. Se no final ele tiver menos elementos que o array, algum valor se repetiu.

## Complexidade

- **Tempo:** O(n), uma passada pelo array.
- **Espaço:** O(n), o set pode guardar todos os números.

## Para melhorar

- [ ] Parar no primeiro repetido, usando o retorno do `set.add`.
