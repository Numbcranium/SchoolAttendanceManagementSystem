import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AttendanceManager {
    private final List<Student> students;
    Scanner sc;

    public AttendanceManager() {
        students = new ArrayList<>();
        sc = new Scanner(System.in);
    }

    public void pause() {
        System.out.println("\n" + "Press Enter to continue...(auto in 4s)");
        try {
            long start = System.currentTimeMillis();

            while ((System.currentTimeMillis() - start) < 4000) {
                if (System.in.available() > 0) {
                    sc.nextLine();
                    break;
                }
                Thread.sleep(100);
            }
        } catch (Exception e) {
            sc.nextLine();
        }
    }

    public void addStudent() {
        System.out.println("==== Enter student ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("==== Enter student name: ");
        String name = sc.nextLine();

        students.add(new Student(id, name));
        System.out.println("Student added successfully....Redirecting back to console.");
        pause();
    }

    public void markAttendance() {
        if (students.isEmpty()) {
            System.out.println("No students have been added. Please add students before you can continue..... Redirecting back to console.");
            pause();
            return;
        }

        System.out.println("\n" + "==== Mark attendance: ");
        for (Student s : students) {
            System.out.println("Is " + s.getName() + " present? (y/n): ");

            String response;
            while (true) {
                response = sc.nextLine().trim().toLowerCase();
                if (response.equals("y") || response.equals("n")) {
                    break;
                }
                System.out.println("Enter 'y' or 'n': ");
            }
            s.setAttendance(response.equals("y"));
        }
        System.out.println("Attendance marked successfully.... Redirecting back to console.");
        pause();
    }

    public void viewAttendance() {
        if (students.isEmpty()) {
            System.out.println("No student records found..... Redirecting back to console.");
            pause();
            return;
        }

        System.out.println("\n" + "==== Attendance Records ====");
        for (Student s : students) {
            System.out.println(s);
        }
        pause();
    }

}
