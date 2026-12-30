# 242. Valid Anagram

[LeetCode](https://leetcode.com/problems/valid-anagram/) · Easy · Ordenação

## Problema

Dizer se `t` é um anagrama de `s`, ou seja, se usa as mesmas letras nas mesmas quantidades.

| Entrada | Saída |
|---|---|
| `s = "anagram"`, `t = "nagaram"` | `true` |
| `s = "rat"`, `t = "car"` | `false` |

## Ideia

Ordenar as letras das duas strings e comparar. Se forem anagramas, ficam idênticas depois de ordenadas.

Comparar só o conjunto de letras não basta: `aab` e `abb` têm as mesmas letras, mas em quantidades diferentes.

## Complexidade

- **Tempo:** O(n log n), por causa da ordenação.
- **Espaço:** O(n), pelos dois arrays de caracteres.

## Para melhorar

- [ ] Resolver em O(n), sem ordenar.
