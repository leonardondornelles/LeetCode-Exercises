import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[2] / "tests"))
import check

Solution = check.load_solution(__file__)

cases = [
    # s, esperado
    ("()", True),
    ("()[]{}", True),
    ("(]", False),
    ("([])", True),
    ("([)]", False),
    ("(", False),
    ("]", False),
    ("(()", False),
    ("())", False),
    ("{[()()]}", True),
]

for s, expected in cases:
    check.equal(s, expected, Solution().isValid(s))

check.finish()
