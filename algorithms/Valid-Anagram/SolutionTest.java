class SolutionTest {
    public static void main(String[] args) {
        test("anagram", "nagaram", true);
        test("rat", "car", false);
        test("a", "a", true);
        test("a", "b", false);
        test("ab", "a", false);
        test("a", "ab", false);
        test("aab", "abb", false);
        test("aacc", "ccac", false);
        test("listen", "silent", true);
        Check.finish();
    }

    private static void test(String s, String t, boolean expected) {
        Check.equal(s + ", " + t, expected, new Solution().isAnagram(s, t));
    }
}
