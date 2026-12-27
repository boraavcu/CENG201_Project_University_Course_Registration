// Bora Avcu - 250444902
// Represents a registered student stored in StudentList
public class Student {
    private int studentId;
    private String name;
    private String department;
    private double gpa;
    private int completedCredits;

    public Student(int studentId, String name, String department, double gpa, int completedCredits) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;
    }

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

    // Keep GPA within the 0.0 - 4.0 university scale
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        }
    }

    public int getCompletedCredits() {
        return completedCredits;
    }

    // Do not allow negative completed credit counts
    public void setCompletedCredits(int completedCredits) {
        if (completedCredits >= 0) {
            this.completedCredits = completedCredits;
        }
    }

    @Override
    public String toString() {
        return "[" + studentId + "] " + name + " - " + department
                + " (GPA: " + gpa + ", Credits: " + completedCredits + ")";
    }
}
