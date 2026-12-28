class SolutionTest {
    public static void main(String[] args) {
        test("III", 3);
        test("LVIII", 58);
        test("MCMXCIV", 1994);
        test("I", 1);
        test("IV", 4);
        test("IX", 9);
        test("XL", 40);
        test("XC", 90);
        test("CD", 400);
        test("CM", 900);
        test("MMMDCCCLXXXVIII", 3888);
        test("MMMCMXCIX", 3999);
        Check.finish();
    }

    private static void test(String s, int expected) {
        Check.equal(s, expected, new Solution().romanToInt(s));
    }
}
