
package Class;

public class BugMassivi {

    public static void main(String[] args) {

        Bug[] bugs = {new Bug("Login error", "CRITICAL"),
                new Bug("Button error", "MAJOR"),
                new Bug("Color error", "MINOR"),
                new Bug("Payment error", "CRITICAL"),
                new Bug("Page error", "MAJOR")};

        bugs[1].resolve();
        bugs[3].resolve();

        int openCount = 0;
        int criticalCount = 0;
        int majorCount = 0;
        int minorCount = 0;

        boolean releaseBlocked = false;

        for (int i = 0; i < bugs.length; i++) {

            if (bugs[i].status.equals("OPEN")) {
                openCount++;
            }

            if (bugs[i].severity.equals("CRITICAL")
                    && bugs[i].status.equals("OPEN")) {
                releaseBlocked = true;
            }

            if (bugs[i].severity.equals("CRITICAL")) {
                criticalCount++;
            } else if (bugs[i].severity.equals("MAJOR")) {
                majorCount++;
            } else if (bugs[i].severity.equals("MINOR")) {
                minorCount++;
            }
        }

        System.out.println("Open bugs: " + openCount);

        if (releaseBlocked) {
            System.out.println("RELEASE BLOCKED");
        } else {
            System.out.println("RELEASE ALLOWED");
        }

        System.out.println("CRITICAL: " + criticalCount);
        System.out.println("MAJOR: " + majorCount);
        System.out.println("MINOR: " + minorCount);
    }
}
