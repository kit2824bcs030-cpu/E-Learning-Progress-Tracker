import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s = new Student();
        Course c = new Course();
        Progress p = new Progress();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Add Progress");
            System.out.println("4. View Progress");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    s.addStudent(name);
                    break;

                case 2:
                    System.out.print("Enter course: ");
                    String course = sc.next();
                    c.addCourse(course);
                    break;

                case 3:
                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();

                    System.out.print("Course ID: ");
                    int cid = sc.nextInt();

                    System.out.print("Completion %: ");
                    int comp = sc.nextInt();

                    p.addProgress(sid, cid, comp);
                    break;

                case 4:
                    p.viewProgress();
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}