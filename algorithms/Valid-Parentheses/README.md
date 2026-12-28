# 20. Valid Parentheses

[LeetCode](https://leetcode.com/problems/valid-parentheses/) · Easy · Pilha

## Problema

Dada uma string só com `()[]{}`, dizer se todo símbolo aberto é fechado pelo tipo certo e na ordem certa.

| Entrada | Saída |
|---|---|
| `"()[]{}"` | `true` |
| `"([])"` | `true` |
| `"([)]"` | `false` |

## Ideia

O último símbolo aberto tem que ser o primeiro a fechar, que é o comportamento de uma pilha:

- ao abrir, empilha;
- ao fechar, desempilha e confere se é o par correspondente;
- se a pilha estiver vazia ao fechar, ou sobrar algo no final, é inválida.

## Complexidade

- **Tempo:** O(n), cada símbolo entra e sai da pilha no máximo uma vez.
- **Espaço:** O(n), quando todos os símbolos são de abertura.
