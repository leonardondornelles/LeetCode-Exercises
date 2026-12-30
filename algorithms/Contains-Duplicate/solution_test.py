import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[2] / "tests"))
import check

Solution = check.load_solution(__file__)

cases = [
    # nome, nums, esperado
    ("exemplo 1", [1, 2, 3, 1], True),
    ("exemplo 2", [1, 2, 3, 4], False),
    ("exemplo 3", [1, 1, 1, 3, 3, 4, 3, 2, 4, 2], True),
    ("um elemento", [1], False),
    ("dois iguais", [7, 7], True),
    ("sinais opostos", [-1, 1], False),
    ("negativos repetidos", [-5, 0, -5], True),
    ("limites", [10**9, -(10**9), 10**9], True),
]

for name, nums, expected in cases:
    check.equal(name, expected, Solution().containsDuplicate(nums))

check.finish()
