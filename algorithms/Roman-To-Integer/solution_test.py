import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[2] / "tests"))
import check

Solution = check.load_solution(__file__)

cases = [
    # s, esperado
    ("III", 3),
    ("LVIII", 58),
    ("MCMXCIV", 1994),
    ("I", 1),
    ("IV", 4),
    ("IX", 9),
    ("XL", 40),
    ("XC", 90),
    ("CD", 400),
    ("CM", 900),
    ("MMMDCCCLXXXVIII", 3888),
    ("MMMCMXCIX", 3999),
]

for s, expected in cases:
    check.equal(s, expected, Solution().romanToInt(s))

check.finish()
