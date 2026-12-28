import java.util.Arrays;

class SolutionTest {
    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 6};
        test(nums, 5, 2);
        test(nums, 2, 1);
        test(nums, 7, 4);
        test(nums, 0, 0);
        test(nums, 1, 0);
        test(nums, 6, 3);
        test(new int[] {1}, 0, 0);
        test(new int[] {1}, 1, 0);
        test(new int[] {1}, 2, 1);
        test(new int[] {-5, -2, 0, 4, 9}, -3, 1);
        Check.finish();
    }

    private static void test(int[] nums, int target, int expected) {
        Check.equal(Arrays.toString(nums) + ", target = " + target,
                expected, new Solution().searchInsert(nums, target));
    }
}
