// Bora Avcu - 250444902
// Stores a course registration request placed into RegistrationQueue
public class RegistrationRequest {
    private int studentId;
    private String courseCode;
    private long requestTime; // Unix timestamp in milliseconds

    public RegistrationRequest(int studentId, String courseCode, long requestTime) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.requestTime = requestTime;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public long getRequestTime() {
        return requestTime;
    }

    @Override
    public String toString() {
        return "[Request] Student: " + studentId + " -> Course: " + courseCode + " (Time: " + requestTime + ")";
    }
}
