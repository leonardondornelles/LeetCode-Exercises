import java.util.Objects;

/** Comparacao minima para os testes, sem depender de JUnit. */
class Check {
    private static int passed = 0;
    private static int failed = 0;

    static void equal(String name, Object expected, Object actual) {
        if (Objects.equals(expected, actual)) {
            passed++;
            System.out.println("  ok    " + name);
        } else {
            failed++;
            System.out.println("  FALHA " + name + ": esperado " + expected + ", veio " + actual);
        }
    }

    /** Chamar no fim do main: sai com codigo 1 se algum caso falhou. */
    static void finish() {
        System.out.println("  " + passed + " ok, " + failed + " falha(s)");
        if (failed > 0) System.exit(1);
    }
}
