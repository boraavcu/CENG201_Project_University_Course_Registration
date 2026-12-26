// Model class that holds basic academic details for a registered student
public class Student {
    private int studentId;
    private String name;
    private String department;
    private double gpa;
    private int completedCredits;

    // Creates a Student object with all required fields from Task 1
    public Student(int studentId, String name, String department, double gpa, int completedCredits) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;
    }

    // Standard getters and setters (unlike DropRecord/Request, a student's GPA or credits can change over time)
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getGpa() {
        return gpa;
    }

    // Simple guard so GPA stays within the valid 0.0 - 4.0 university scale
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        }
    }

    public int getCompletedCredits() {
        return completedCredits;
    }

    // Prevents negative credit values from being assigned accidentally
    public void setCompletedCredits(int completedCredits) {
        if (completedCredits >= 0) {
            this.completedCredits = completedCredits;
        }
    }

    // Clean one-line summary used when printing StudentList in console or GUI
    @Override
    public String toString() {
        return "[" + studentId + "] " + name + " - " + department
                + " (GPA: " + gpa + ", Credits: " + completedCredits + ")";
    }
}
