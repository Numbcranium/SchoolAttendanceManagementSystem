//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    AttendanceManager manager = new AttendanceManager();
    int choice;

    do {
        System.out.println("\n" + "==== Schoolgit Attendance Management System ====");
        System.out.println("= 1. Add Student                            =");
        System.out.println("= 2. Mark Attendance                        =");
        System.out.println("= 3. View Attendance                        =");
        System.out.println("= 4. Exit                                   =");
        System.out.println("= Enter your choice: ");

        while (!manager.sc.hasNextInt()) {
            System.out.println("Invalid input. Enter a number.");
            manager.sc.next();
        }

        choice = manager.sc.nextInt();


        switch (choice) {
            case 1 -> manager.addStudent();
            case 2 -> manager.markAttendance();
            case 3 -> manager.viewAttendance();
            case 4 -> System.out.println("Exiting... Goodbye.");
            default -> {
                    System.out.println("Invalid choice. Try again.... Redirecting back to console.");
            }

        }
    }while (choice != 4);
    }

}