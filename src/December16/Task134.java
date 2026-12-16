package December16;

public class Task134 {
    public static void main(String[] args) {
        int [] array = {3, 7, 3, 9, 7, 1};

        System.out.print("Tekrarlanan elementler: ");

        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array [i] == array [j]) {
                    System.out.print(array[i] + " ");
                    break;
                }
            }
        }
    }
}
