package Class;

public class MathUtils {
    static int max(int[] numbers) {
        int max = numbers[0];

        for (int i = 0; i < numbers.length; i++) {
            if(numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }

    static int min(int[] numbers) {
        int min = numbers[0];

        for(int i = 0; i < numbers.length; i++) {
            if(numbers[i] < min) {
                min = numbers[i];
            }
        }
        return min;
    }

    static double average (int[] numbers) {
        int sum = 0;

        for(int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        return (double) sum/numbers.length;
    }

    static void isPrime (int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            boolean prime = true;

            if (numbers[i] < 2) {
                prime = false;
            } else {
                for(int j = 2; j < numbers[i]; j++) {
                    if(numbers[i] % j == 0) {
                        prime = false;
                        break;
                    }
                }
            }
            System.out.println(numbers[i] + " " + prime);
        }
    }

   public static void main(String[] args) {
        int[] numbers = {10, 25, 6, 8, 4, 2, 11};
       System.out.println("Maksimum: " + MathUtils.max(numbers));
       System.out.println("Minimum: " + MathUtils.min(numbers));
       System.out.println("Ortalama: " + MathUtils.average(numbers));
       MathUtils.isPrime(numbers);

   }
}
