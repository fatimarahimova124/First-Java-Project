package Methods;

public class Task9 {
    public static boolean assertTrue(boolean condition, String testName) {
        boolean passed = condition;
        if (passed) {
            System.out.println("Passed: " + testName);
        } else {
            System.out.println("Failed:" + testName);
        }
        return passed;
    }

    public static boolean assertContains(String actual, String expectedPart, String testName) {
        boolean passed = actual.contains(expectedPart);

        if (passed) {
            System.out.println("Passed: " + testName);
        } else {
            System.out.printf("Failed: %s — gözlənilən hissə: '%s', faktiki mətn: '%s'%n", testName, expectedPart, actual);
        }
        return passed;
    }

    public static void main(String[] args) {
        assertTrue(5<10, "Muqayise testi");
        assertContains("Register", "Login", "UI testi");

    }
}
