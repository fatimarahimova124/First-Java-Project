package Methods;

public class Task5 {
    public static int indexOf(String[] arr, String target) {

        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(target)) {
                return i;
            }
        }
                return -1;
    }
    public static void main(String[] args) {
        String[] names = {"Fatima", "Lale", "Yasemen"};
        System.out.println(indexOf(names, "Fatima"));
        System.out.println(indexOf(names, "Murad"));
    }
}
