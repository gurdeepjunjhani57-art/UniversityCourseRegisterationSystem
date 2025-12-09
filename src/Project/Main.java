
package Project;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Teachers
        Teacher t1 = new Teacher(1, "Arifa Mustafa", "OOP");
        Teacher t2 = new Teacher(2, "Umat UL Shaiya", "OOP LAB");

        // Courses in array
        Course[] courses = {
            new Course(1, "OOP", 3, "Standard", t1.name),
            new Course(2, "DBMS Lab", 1, "Lab", t2.name),
            new Course(3, "Final Year Project", 2, "Project", t1.name)
        };

        System.out.println("Enter Student ID: ");
        int sid = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Student Name: ");
        String sname = sc.nextLine();

        Student s = new Student(sid, sname);

        int choice;

        do {
            System.out.println("\nAvailable Courses:");
            for (int i = 0; i < courses.length; i++) {
                System.out.println((i + 1) + ". " + courses[i].name + " - " + courses[i].type);
            }

            System.out.println("Enter course number to register (0 to finish): ");
            choice = sc.nextInt();

            if (choice > 0 && choice <= courses.length) {
                s.registerCourse(courses[choice - 1]);
            }

        } while (choice != 0);

        // Show registered courses
        s.showCourses();

        // Fee calculation using polymorphism
        int total = 0;
        Fee fee;

        for (int i = 0; i < s.count; i++) {
            Course c = s.registered[i];

            if (c.type.equals("Standard")) {
                fee = new StandardCourseFee();
            } else if (c.type.equals("Lab")) {
                fee = new LabCourseFee();
            } else {
                fee = new ProjectCourseFee();
            }

            total += fee.calculateFee(c);
        }

        System.out.println("\nTotal Fee = Rs. " + total);
        sc.close();
    }
}