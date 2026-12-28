# LeetCode Exercises

Minhas soluções de exercícios do [LeetCode](https://leetcode.com/problemset/), em Java.

## Resolvidos

| # | Problema | Dificuldade | Padrão | Tempo | Espaço |
|---:|---|---|---|---|---|
| 1 | [Two Sum](algorithms/Two-Sum/) | Easy | Força bruta | O(n²) | O(1) |
| 9 | [Palindrome Number](algorithms/Palindrome-Number/) | Easy | String | O(n) | O(n) |
| 13 | [Roman to Integer](algorithms/Roman-To-Integer/) | Easy | Hash map | O(n) | O(1) |
| 20 | [Valid Parentheses](algorithms/Valid-Parentheses/) | Easy | Pilha | O(n) | O(n) |
| 35 | [Search Insert Position](algorithms/Search-Insert-Position/) | Easy | Busca binária | O(log n) | O(1) |

## Próximos

- **Strings:** 14. Longest Common Prefix (Easy)
- **Dois ponteiros:** 26. Remove Duplicates from Sorted Array (Easy), 27. Remove Element (Easy), 11. Container With Most Water (Medium), 15. 3Sum (Medium)
- **Sliding window:** 3. Longest Substring Without Repeating Characters (Medium)
- **Lista ligada:** 21. Merge Two Sorted Lists (Easy), 2. Add Two Numbers (Medium), 19. Remove Nth Node From End of List (Medium)
- **Busca binária:** 34. Find First and Last Position of Element in Sorted Array (Medium), 33. Search in Rotated Sorted Array (Medium)
- **Backtracking:** 22. Generate Parentheses (Medium), 39. Combination Sum (Medium)

## Estrutura

```text
algorithms/<Problema>/
  README.md           resumo, ideia e complexidade
  solution.java       código como enviado ao LeetCode
  SolutionTest.java   casos de teste
tests/Check.java      comparação usada pelos testes
run-tests.ps1         compila e roda os testes
```

## Testes

Precisa de um JDK 9 ou mais novo (só o JRE não basta). Todos os exercícios:

```powershell
powershell -ExecutionPolicy Bypass -File .\run-tests.ps1
```

Só um:

```powershell
powershell -ExecutionPolicy Bypass -File .\run-tests.ps1 Two-Sum
```

O script acrescenta `import java.util.*;` a uma cópia temporária da solução, porque o LeetCode já faz esse import sozinho.
