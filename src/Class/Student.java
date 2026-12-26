package Class;

public class Student {
    String name;
    String lastname;
    double[] grades;

    Student(String name, String lastname, double[] grades) {
        this.name = name;
        this.lastname = lastname;
        this.grades = grades;
    }

    double getAverage() {
        double sum = 0;
        for (int i = 0; i < grades.length; i++ ) {
        sum += grades[i];

        }
        return sum/ grades.length;
    }

    double getMaxGrade() {
        double max = grades[0];

        for (int i = 0; i < grades.length; i++) {
            if(grades[i] > max) {
                max = grades[i];
            }
        }
        return max;
    }

    boolean hasPassed() {
        return getAverage() >=51;
    }

    public static void main(String[] args) {

        Student[] students = {new Student("Arif", "Ibrahimli", new double[]{92, 93.5, 98.5}),
                              new Student("Yasemen", "Huseynova", new double[]{85, 91.7, 100}),
                              new Student("Lale", "Eliyeva", new double[]{55, 65,77,5})
        };

        Student bestStudent = students[0];
        for (int i = 0; i<students.length; i++) {
        if (students[i].getAverage() > bestStudent.getAverage()) {
            bestStudent = students[i];
        }
        }

        for (int i = 0; i< students.length; i++) {
            System.out.println("Ad: " + students[i].name);
            System.out.println("Soyad: " + students[i].lastname);
            System.out.println("Ortalama: " + students[i].getAverage());
            System.out.println("En yuksek qiymet: " + students[i].getMaxGrade());
            System.out.println("Kecib: " + students[i].hasPassed());

        }
        System.out.println("En yuksek ortalamali telebe:");
        System.out.println(bestStudent.name + " " + bestStudent.lastname);
        System.out.println("Ortalama: " + bestStudent.getAverage());
}


}