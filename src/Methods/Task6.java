package Methods;

public class Task6 {
    public static int kvadratSahe(int a) {
        return a * a;
    }

    public static int duzbucaqliSahe (int a, int b) {
        return a * b;
    }

    public static double daireSahe (double radius) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        System.out.println("Kvadrat: " + kvadratSahe(9));
        System.out.println("Duzbucaqli: " + duzbucaqliSahe(8,9));
        System.out.println("Daire: " + daireSahe(25.0));
    }
}
