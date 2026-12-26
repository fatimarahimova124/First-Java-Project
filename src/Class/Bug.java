package Class;

public class Bug {
    int id;
    String title;
    String severity;
    String status;
    String developer;

    static int counter = 1;

    Bug(String title, String severity) {
        this.id = counter;
        counter++;

        this.title = title;
        this.severity = severity;
        this.status = "OPEN";
    }

    void assignTo(String dev) {
        developer = dev;
        System.out.println("Bug " + id + " assigned to " + dev);
    }

    void resolve() {
        status = "RESOLVED";
        System.out.println("Bug " + id + " resolved.");
    }

    void reopen() {
        if (status.equals("RESOLVED")) {
            status = "OPEN";
            System.out.println("Bug " + id + " reopened.");
        } else {
            System.out.println("Bug yalniz RESOLVED olduqda yeniden acila biler");
        }
    }
    public static void main(String[] args) {

        Bug bug1 = new Bug("Login xetasi", "CRITICAL");
        Bug bug2 = new Bug("Duyme islemir", "MAJOR");
        Bug bug3 = new Bug("Olcu ile bagli problem", "MINOR");

        System.out.println("Bug ID: " + bug1.id);
        System.out.println("Title: " + bug1.title);
        System.out.println("Severity: " + bug1.severity);
        System.out.println("Status: " + bug1.status);


        bug1.assignTo("Lale");

        bug1.resolve();

        bug1.reopen();

        System.out.println("Current status: " + bug1.status);
    }
}
