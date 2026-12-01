public class HomeWork4_5 {
    static void main(String[] args) {

        String sent1 = "Hami Java oyrenmeye calisir";
        System.out.println(sent1.length());
        String sent2 = sent1.replace("a","");
        System.out.println(sent2.length());
        int say = sent1.length() - sent2.length();
        System.out.println(say);
    }
}
