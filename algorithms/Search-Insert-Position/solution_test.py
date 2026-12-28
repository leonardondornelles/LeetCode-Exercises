import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[2] / "tests"))
import check

Solution = check.load_solution(__file__)

cases = [
    # nums, target, esperado
    ([1, 3, 5, 6], 5, 2),
    ([1, 3, 5, 6], 2, 1),
    ([1, 3, 5, 6], 7, 4),
    ([1, 3, 5, 6], 0, 0),
    ([1, 3, 5, 6], 1, 0),
    ([1, 3, 5, 6], 6, 3),
    ([1], 0, 0),
    ([1], 1, 0),
    ([1], 2, 1),
    ([-5, -2, 0, 4, 9], -3, 1),
]

for nums, target, expected in cases:
    check.equal(f"{nums}, target = {target}", expected, Solution().searchInsert(nums, target))

check.finish()
