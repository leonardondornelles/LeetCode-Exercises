import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[2] / "tests"))
import check

Solution = check.load_solution(__file__)

cases = [
    # x, esperado
    (121, True),
    (-121, False),
    (10, False),
    (0, True),
    (7, True),
    (1221, True),
    (1231, False),
    (2**31 - 1, False),
    (-(2**31), False),
]

for x, expected in cases:
    check.equal(f"x = {x}", expected, Solution().isPalindrome(x))

check.finish()
