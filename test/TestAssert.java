/**
 * Shared assertion helper for ProgramSuiteTest and modular package test batches.
 */
public final class TestAssert {

    private static int assertionsPassed = 0;

    private TestAssert() {}

    public static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("Test failed: " + message);
        }
        assertionsPassed++;
    }

    public static void checkThrows(Class<? extends Throwable> expected, Runnable action, String message) {
        try {
            action.run();
        } catch (Throwable ex) {
            if (expected.isInstance(ex)) {
                assertionsPassed++;
                return;
            }
            throw new AssertionError(
                    message + " (expected " + expected.getSimpleName() + ", got " + ex.getClass().getSimpleName() + ")",
                    ex
            );
        }
        throw new AssertionError(message + " (expected exception " + expected.getSimpleName() + " was not thrown)");
    }

    public static int getAssertionsPassed() {
        return assertionsPassed;
    }
}
