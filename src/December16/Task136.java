package December16;

public class Task136 {
    public static void main(String[] args) {
        String soz = "Level";
        boolean palindrom = true;
        soz = soz.toLowerCase();

        for (int i = 0; i < soz.length()/2; i++) {

            if (soz.charAt(i) != soz.charAt(soz.length()- 1 -i)) {
                palindrom = false;
                break;
            }
        }
        System.out.println("Level palindromdur: " + palindrom);
    }
}
