// Bora Avcu - 250444902
// Stores a dropped-course record managed in DropStack
public class DropRecord {
    private int studentId;
    private String courseCode;
    private long dropTime; // Unix timestamp in milliseconds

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

    @Override
    public String toString() {
        return "[Drop] Student: " + studentId + " - Course: " + courseCode + " (Time: " + dropTime + ")";
    }
}
