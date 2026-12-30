import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[2] / "tests"))
import check

Solution = check.load_solution(__file__)

cases = [
    # s, t, esperado
    ("anagram", "nagaram", True),
    ("rat", "car", False),
    ("a", "a", True),
    ("a", "b", False),
    ("ab", "a", False),
    ("a", "ab", False),
    ("aab", "abb", False),
    ("aacc", "ccac", False),
    ("listen", "silent", True),
]

for s, t, expected in cases:
    check.equal(f"{s}, {t}", expected, Solution().isAnagram(s, t))

check.finish()
