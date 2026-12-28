import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[2] / "tests"))
import check

Solution = check.load_solution(__file__)

cases = [
    # nome, nums, target, esperado
    ("exemplo 1", [2, 7, 11, 15], 9, [0, 1]),
    ("exemplo 2", [3, 2, 4], 6, [1, 2]),
    ("numeros iguais", [3, 3], 6, [0, 1]),
    ("negativos", [-1, -2, -3, -4, -5], -8, [2, 4]),
    ("par nas pontas", [1, 10, 20, 5], 6, [0, 3]),
]

for name, nums, target, expected in cases:
    actual = Solution().twoSum(nums, target)
    # O enunciado aceita os indices em qualquer ordem, entao ordena antes de comparar.
    check.equal(name, expected, sorted(actual) if actual else actual)

check.finish()
