package Methods;

public class Task10 {
    public static double calcFailRate(int failed, int total) {
        return (double) failed/total * 100;
    }
public static String getStatus(double failRate) {
        if (failRate == 0) {
            return "STABLE";
        } else if(failRate == 100) {
            return "BROKEN";
        } else {
            return "FLAKY";
            }
        }
 public static void printTable(String[] tests, int[] totalRuns, int[] failedRuns ) {
     System.out.printf("%-15s %-15s %-15s%n","Test", "Fail Rate","Status");
     for (int i = 0; i < tests.length; i++) {
         double rate = calcFailRate(failedRuns[i], totalRuns[i]);
         String status = getStatus(rate);
         System.out.printf("%-15s %-15.2f%% %-15s%n", tests[i], rate, status);
     }
 }
 public static boolean isReleaseBlocked(int[] totalRuns, int[] failedRuns){
        for (int i = 0; i < failedRuns.length; i++) {
            double rate = calcFailRate(failedRuns[i], totalRuns[i]);
            if (getStatus(rate).equals("BROKEN")) {
                return true;
            }
        }
                return false;
 }
public static void main(String[] args) {
    String[] tests = {"loginTest", "searchTest", "checkoutTest", "profileTest"};
    int[] totalRuns = {10, 10, 10, 10};
    int[] failedRuns = {0, 3, 10, 1};
    printTable(tests, totalRuns, failedRuns);
    if(isReleaseBlocked(totalRuns, failedRuns)) {
        System.out.println("RELEASE BLOCKED");
    } else {
        System.out.println("RELEASE OK");
    }
}

}


