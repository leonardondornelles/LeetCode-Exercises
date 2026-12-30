# LeetCode Exercises

Minhas soluções de exercícios do [LeetCode](https://leetcode.com/problemset/), em Java e, aos poucos, em Python.

## Resolvidos

| # | Problema | Dificuldade | Padrão | Tempo | Espaço |
|---:|---|---|---|---|---|
| 1 | [Two Sum](algorithms/Two-Sum/) | Easy | Hash map | O(n) | O(n) |
| 9 | [Palindrome Number](algorithms/Palindrome-Number/) | Easy | String | O(n) | O(n) |
| 13 | [Roman to Integer](algorithms/Roman-To-Integer/) | Easy | Hash map | O(n) | O(1) |
| 20 | [Valid Parentheses](algorithms/Valid-Parentheses/) | Easy | Pilha | O(n) | O(n) |
| 35 | [Search Insert Position](algorithms/Search-Insert-Position/) | Easy | Busca binária | O(log n) | O(1) |
| 217 | [Contains Duplicate](algorithms/Contains-Duplicate/) | Easy | Hash set | O(n) | O(n) |
| 242 | [Valid Anagram](algorithms/Valid-Anagram/) | Easy | Ordenação | O(n log n) | O(n) |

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
  solution.java       solução em Java, como enviada ao LeetCode
  SolutionTest.java   testes em Java
  solution.py         solução em Python (opcional)
  solution_test.py    testes em Python
tests/                código de apoio dos testes
run-tests.ps1         roda os testes das duas linguagens
```

## Testes

Todas as soluções que existirem:

```powershell
powershell -ExecutionPolicy Bypass -File .\run-tests.ps1
```

Só um exercício, ou só uma linguagem:

```powershell
powershell -ExecutionPolicy Bypass -File .\run-tests.ps1 Two-Sum -Language python
```

Os testes em Python também rodam direto, em qualquer sistema:

```powershell
python algorithms/Two-Sum/solution_test.py
```

- **Java:** precisa de um JDK 9 ou mais novo (só o JRE não basta).
- **Python:** precisa do Python 3, sem instalar pacotes.

Os testes já incluem os imports que o LeetCode faz sozinho, como `java.util.*` e `typing.List`. Assim dá para colar o código do site sem mudar nada.
