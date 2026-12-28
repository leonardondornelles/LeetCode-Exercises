# 13. Roman to Integer

[LeetCode](https://leetcode.com/problems/roman-to-integer/) · Easy · Hash map

## Problema

Converter um numeral romano válido, entre 1 e 3999, para inteiro.

| Entrada | Saída |
|---|---|
| `"III"` | `3` |
| `"LVIII"` | `58` |
| `"MCMXCIV"` | `1994` |

## Ideia

Guardar o valor de cada símbolo em um `HashMap` e comparar cada um com o seguinte:

- se for menor que o próximo, subtrai (`IV` = -1 + 5);
- senão, soma.

O último símbolo não tem próximo, então é sempre somado no final.

## Complexidade

- **Tempo:** O(n), uma passada pela string.
- **Espaço:** O(1), o mapa tem sempre 7 entradas.
