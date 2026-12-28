# 9. Palindrome Number

[LeetCode](https://leetcode.com/problems/palindrome-number/) · Easy · String

## Problema

Dizer se um inteiro é lido da mesma forma nos dois sentidos.

| Entrada | Saída | Motivo |
|---|---|---|
| `121` | `true` | |
| `-121` | `false` | invertido fica `121-` |
| `10` | `false` | invertido fica `01` |

## Ideia

Converter o número para string, inverter com `StringBuilder` e comparar com o original. O sinal de menos faz todo negativo falhar, sem precisar de um caso especial.

## Complexidade

Com `n` sendo a quantidade de dígitos:

- **Tempo:** O(n).
- **Espaço:** O(n), por causa da string e da cópia invertida.

## Para melhorar

- [ ] Resolver sem string, invertendo só metade dos dígitos, em O(1) de espaço.
