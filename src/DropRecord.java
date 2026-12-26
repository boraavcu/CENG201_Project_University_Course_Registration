// Holds the details of a course drop action so we can keep track of it in DropStack
public class DropRecord {
    private int studentId;
    private String courseCode;
    private long dropTime;

    // Creates a new drop record with student id, dropped course, and timestamp
    public DropRecord(int studentId, String courseCode, long dropTime) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.dropTime = dropTime;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public long getDropTime() {
        return dropTime;
    }

    // Readable single line format for console output and the Swing GUI
    @Override
    public String toString() {
        return "[Drop] Student: " + studentId + " - Course: " + courseCode + " (Time: " + dropTime + ")";
    }
}
