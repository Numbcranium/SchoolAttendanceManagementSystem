import java.time.LocalDate;

public class Student {
    private final int id;
    private final String name;
    private boolean isPresent;
    private LocalDate attendanceDate;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.isPresent = false;
        this.attendanceDate = null;
    }

    public int getId() { return id;}
    public String getName() { return name;}
    public boolean isPresent() { return isPresent;}
    public LocalDate getAttendanceDate() { return attendanceDate;}

    public void setAttendance( boolean present) {
        this.isPresent = present;
        if (present) {
            this.attendanceDate = LocalDate.now();
        }else {
            this.attendanceDate = null;
        }
    }

    public String toString() {
        String status = isPresent ? "Present" : "Absent";
        String dateInfo = (attendanceDate != null) ? attendanceDate.toString() : "-";
        return "ID: " + id + " | Name: " + name + " | Status: " + status + " | Date: " + dateInfo;
    }
}