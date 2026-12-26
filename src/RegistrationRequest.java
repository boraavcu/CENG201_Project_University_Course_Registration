// Data class for a student's course registration request waiting in the queue
public class RegistrationRequest {
    private int studentId;
    private String courseCode;
    private long requestTime; // timestamp in milliseconds showing when the request arrived

    // Initializes a new registration request before adding it to RegistrationQueue
    public RegistrationRequest(int studentId, String courseCode, long requestTime) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.requestTime = requestTime;
    }

    // Only getters are provided because a submitted request should stay unchanged in the queue
    public int getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public long getRequestTime() {
        return requestTime;
    }

    // Formats request details on one line for console printing and GUI display
    @Override
    public String toString() {
        return "[Request] Student: " + studentId + " -> Course: " + courseCode + " (Time: " + requestTime + ")";
    }
}
