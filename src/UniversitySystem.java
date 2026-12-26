// Brings StudentList, RegistrationQueue, DropStack, and Merge Sort together in one system
public class UniversitySystem {
    private StudentList studentList;
    private RegistrationQueue registrationQueue;
    private DropStack dropStack;
    // Keeps the latest status message so the Swing GUI log panel can show what just happened
    private String lastActionMessage;

    // Initializes all three underlying data structures as empty
    public UniversitySystem() {
        this.studentList = new StudentList();
        this.registrationQueue = new RegistrationQueue();
        this.dropStack = new DropStack();
        this.lastActionMessage = "";
    }

    // Wrapper methods to add data into each structure through the central system
    public void addStudent(Student student) {
        studentList.addStudent(student);
    }

    public void addRegistrationRequest(RegistrationRequest request) {
        registrationQueue.enqueue(request);
    }

    public void addDropRecord(DropRecord record) {
        dropStack.push(record);
    }

    // Dequeues the next waiting request and checks if the student is registered before approving
    // (Not: Once kuyruktan ilk istegi cekiyoruz, sonra StudentList icinde o ID gercekten var mi diye bakiyoruz)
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

    // Undoes the most recent course drop by popping it from DropStack and putting it back in the queue
    // (Not: Stack'ten son birakilan dersi alip yeni bir kayit istegi olarak kuyrugun sonuna ekliyoruz)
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

    // Runs Merge Sort on the student linked list and prints everyone from highest GPA to lowest
    public void sortAndPrintStudentsByGpa() {
        studentList.sortByGpa();
        System.out.println("Students Sorted by GPA (Highest to Lowest):");
        studentList.printList();
    }

    // Prints a full snapshot of the student list, waiting queue, and drop stack to console
    public void printSystemState() {
        System.out.println("\n--- Current University System State ---");
        System.out.println("[Student List]");
        studentList.printList();

        System.out.println("\n[Registration Queue - Pending: " + registrationQueue.size() + "]");
        registrationQueue.printQueue();

        System.out.println("\n[Drop Stack - Most Recent on Top]");
        dropStack.printStack();
    }

    // Getters used by Main.java and UniversityGUI to access individual structures and last log text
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

    // Combines all three structures into one text block so the GUI can refresh its main view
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
