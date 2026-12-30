class SolutionTest {
    public static void main(String[] args) {
        test("exemplo 1", new int[] {1, 2, 3, 1}, true);
        test("exemplo 2", new int[] {1, 2, 3, 4}, false);
        test("exemplo 3", new int[] {1, 1, 1, 3, 3, 4, 3, 2, 4, 2}, true);
        test("um elemento", new int[] {1}, false);
        test("dois iguais", new int[] {7, 7}, true);
        test("sinais opostos", new int[] {-1, 1}, false);
        test("negativos repetidos", new int[] {-5, 0, -5}, true);
        test("limites", new int[] {1000000000, -1000000000, 1000000000}, true);
        Check.finish();
    }

    private static void test(String name, int[] nums, boolean expected) {
        Check.equal(name, expected, new Solution().containsDuplicate(nums));
    }
}
