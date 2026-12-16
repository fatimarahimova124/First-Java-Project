package December16;

public class Task139 {
    public static void main(String[] args) {
        int[] responseTimes = {200, 450, 1200, 800, 1500, 600, 1000, 400};
        int sum = 0;
        int max = responseTimes[0];
        int slowCount = 0;

        for (int i = 0; i < responseTimes.length; i++) {
            sum += responseTimes[i];

            if (responseTimes[i] > max) {
                max = responseTimes[i];
            }
            if (responseTimes[i] > 1000) {
                slowCount++;
            }
        }

        double average = (double) sum/responseTimes.length;
        double slowpercentage = (double) slowCount/ responseTimes.length * 100;

            System.out.println("Orta cavab muddeti: " + average);
            System.out.println("En yavas sorgu: " + max + "ms");
            System.out.println("1000 ms-den yavas sorgularin say: " + slowCount);
            System.out.println("Yavas sorgularin payi: " + slowpercentage + "%");

            if (slowpercentage > 10) {
                System.out.println("PERFORMANCE FAILED");
            }


        }
    }
