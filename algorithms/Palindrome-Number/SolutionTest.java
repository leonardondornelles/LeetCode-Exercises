class SolutionTest {
    public static void main(String[] args) {
        test(121, true);
        test(-121, false);
        test(10, false);
        test(0, true);
        test(7, true);
        test(1221, true);
        test(1231, false);
        test(Integer.MAX_VALUE, false);
        test(Integer.MIN_VALUE, false);
        Check.finish();
    }

    private static void test(int x, boolean expected) {
        Check.equal("x = " + x, expected, new Solution().isPalindrome(x));
    }
}
