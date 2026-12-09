import java.util.Scanner;

public class QATasks4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("API cavab muddetini (ms) daxil edin:");
        double response = input.nextDouble();

        System.out.println("Gozlenilen SLA-ni (ms) daxil edin");
        double sla = input.nextDouble();
        
        if (response>sla) {
            System.out.println("PASSED");
        } else if (response<= sla * 1.2) {
            System.out.println("WARNING");
        } else {
            System.out.println("FAILED");
        }

    }
}
