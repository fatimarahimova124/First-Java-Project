package December16;

public class Task132 {
    public static void main(String[] args) {

        int [] array = {5, 8, 12, 3, 14, 7, 2, 20, 10, 9 };

        int sum = 0;
        int max = array [0];
        int min = array [0];
        int evenCount = 0;

        for (int i = 0; i<10; i++) {
            sum += array [i];
            if (array [i] > max) {
                max = array [i];
            } if (array [i] < min) {
                min = array [i];
            } if (array [i] % 2 == 0) {
                evenCount++;
            }

                }
        double average = (double) sum /array.length;

        System.out.print("Ortadan boyuk elementler: ");
        for (int i = 0; i < array.length; i++ ) {
            if (array [i] > average) {
                System.out.print(array [i] + " ");
            }
        }
        System.out.println();
        System.out.println("Cem: " + sum);
        System.out.println("Orta: " + average);
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
        System.out.println("Cut ededlerin sayi: " + evenCount);





    }
}
