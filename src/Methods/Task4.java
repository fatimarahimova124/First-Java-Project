package Methods;

public class Task4 {
        public static int findMax(int[] arr) {
            int max = arr[0];

            for (int i = 1; i < arr.length; i++) {
                    if (arr[i] > max) {
                        max = arr[i];
                    }
            }
            return max;
        }
        public static int findMin(int[] arr) {
            int min = arr[0];

            for (int i = 1; i < arr.length; i++) {
                if (arr[i] < min) {
                    min = arr[i];
                }
            }
            return min;
        }
        public static int average(int[] arr) {
            int sum = 0;

            for (int i = 0; i < arr.length; i++) {
                sum+=arr[i];
            }
            return sum/arr.length;
        }
        public static void main(String[] args) {
            int [] nums = {100, 90, 20, 50, 70};
            System.out.println("Maksimum eded: " + findMax(nums));
            System.out.println("Minimum eded: " + findMin(nums));
            System.out.println("Ortalama: " + average(nums));
        }

}
