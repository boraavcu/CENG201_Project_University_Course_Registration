// Bora Avcu - 250444902
// Central manager integrating StudentList, RegistrationQueue, DropStack, and GPA sorting
public class UniversitySystem {
    private StudentList studentList;
    private RegistrationQueue registrationQueue;
    private DropStack dropStack;
    private String lastActionMessage; // latest status string shown in UniversityGUI log

    public UniversitySystem() {
        this.studentList = new StudentList();
        this.registrationQueue = new RegistrationQueue();
        this.dropStack = new DropStack();
        this.lastActionMessage = "";
    }

    public void addStudent(Student student) {
        studentList.addStudent(student);
    }

    public void addRegistrationRequest(RegistrationRequest request) {
        registrationQueue.enqueue(request);
    }

    public void addDropRecord(DropRecord record) {
        dropStack.push(record);
    }

    // Dequeues the oldest request and verifies that the student ID exists in StudentList
    public void processRegistrationRequest() {
        RegistrationRequest req = registrationQueue.dequeue();
        if (req == null) {
            lastActionMessage = "Registration queue is empty.";
            return;
        }

        Student foundStudent = studentList.findStudent(req.getStudentId());
        if (foundStudent != null) {
            lastActionMessage = "Registration approved: " + foundStudent.getName()
                    + " (ID: " + foundStudent.getStudentId() + ") enrolled in " + req.getCourseCode() + ".";
        } else {
            lastActionMessage = "Registration rejected: Student ID " + req.getStudentId()
                    + " not found for course " + req.getCourseCode() + ".";
        }
        System.out.println(lastActionMessage);
    }

    // Pops the latest dropped course from DropStack and re-adds it to RegistrationQueue
    public void undoLastDrop() {
        DropRecord lastDrop = dropStack.pop();
        if (lastDrop == null) {
            lastActionMessage = "Drop stack is empty. Nothing to undo.";
            return;
        }

        RegistrationRequest reEnrollReq = new RegistrationRequest(
                lastDrop.getStudentId(),
                lastDrop.getCourseCode(),
                System.currentTimeMillis()
        );
        registrationQueue.enqueue(reEnrollReq);

        lastActionMessage = "Undo successful: Re-enqueued " + lastDrop.getCourseCode()
                + " for Student ID " + lastDrop.getStudentId() + ".";
        System.out.println(lastActionMessage);
    }

    public void sortAndPrintStudentsByGpa() {
        studentList.sortByGpa();
        System.out.println("Students Sorted by GPA (Highest to Lowest):");
        studentList.printList();
    }

    public void printSystemState() {
        System.out.println("\n--- Current University System State ---");
        System.out.println("[Student List]");
        studentList.printList();

        System.out.println("\n[Registration Queue - Pending: " + registrationQueue.size() + "]");
        registrationQueue.printQueue();

        System.out.println("\n[Drop Stack - Most Recent on Top]");
        dropStack.printStack();
    }

    public StudentList getStudentList() {
        return studentList;
    }

    public RegistrationQueue getRegistrationQueue() {
        return registrationQueue;
    }

    public DropStack getDropStack() {
        return dropStack;
    }

    public String getLastActionMessage() {
        return lastActionMessage;
    }

    // Builds combined state text for the main text panel in UniversityGUI
    public String formatSystemState() {
        StringBuilder sb = new StringBuilder();
        sb.append("[Student List - Total: ").append(studentList.getSize()).append("]\n");
        sb.append(studentList.formatList()).append("\n");
        sb.append("[Registration Queue - Pending: ").append(registrationQueue.size()).append("]\n");
        sb.append(registrationQueue.formatQueue()).append("\n");
        sb.append("[Drop Stack - Top to Bottom]\n");
        sb.append(dropStack.formatStack());
        return sb.toString();
    }
}
