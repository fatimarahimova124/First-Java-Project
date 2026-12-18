package Methods;

public class Task1 {
    public static void main(String[] args) {
        System.out.println(compareNum(10, 25, 21));
    }

    public static int compareNum(int a, int b, int c) {
        if (a >= b && a >= c) {
            return a;
        } else if (b >= a && b >= c) {
            return b;
        }    else {
                return c;
            }

        }
    }


