class SolutionTest {
    public static void main(String[] args) {
        test("()", true);
        test("()[]{}", true);
        test("(]", false);
        test("([])", true);
        test("([)]", false);
        test("(", false);
        test("]", false);
        test("(()", false);
        test("())", false);
        test("{[()()]}", true);
        Check.finish();
    }

    private static void test(String s, boolean expected) {
        Check.equal(s, expected, new Solution().isValid(s));
    }
}
