import java.util.Arrays;

class SolutionTest {
    public static void main(String[] args) {
        test("exemplo 1", new int[] {2, 7, 11, 15}, 9, 0, 1);
        test("exemplo 2", new int[] {3, 2, 4}, 6, 1, 2);
        test("numeros iguais", new int[] {3, 3}, 6, 0, 1);
        test("negativos", new int[] {-1, -2, -3, -4, -5}, -8, 2, 4);
        test("par nas pontas", new int[] {1, 10, 20, 5}, 6, 0, 3);
        Check.finish();
    }

    private static void test(String name, int[] nums, int target, int a, int b) {
        check(name + " [forca bruta]", new Solution().twoSumBruteForce(nums, target), a, b);
        check(name + " [otimizado]", new Solution().twoSumOptimized(nums, target), a, b);
    }

    // O enunciado aceita os indices em qualquer ordem, entao ordena antes de comparar.
    private static void check(String name, int[] actual, int a, int b) {
        if (actual != null) Arrays.sort(actual);
        Check.equal(name, Arrays.toString(new int[] {a, b}), Arrays.toString(actual));
    }
}
