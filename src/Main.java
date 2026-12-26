// Runs all required console test scenarios for Tasks 1, 2, 3, and 4 in order
public class Main {

    // Entry point: runs each task's test method separately so console output is easy to read
    public static void main(String[] args) {
        runTask1Test();
        runTask2Test();
        runTask3Test();
        runTask4Test();
    }

    // Task 1 scenario: add 5 students, delete 1 by ID, search 1 by ID, then print the list
    private static void runTask1Test() {
        System.out.println("--- TASK 1: STUDENT LIST (LINKED LIST) ---");

        StudentList studentList = new StudentList();
        studentList.addStudent(new Student(250444902, "Bora Avcu", "Computer Engineering", 3.45, 64));
        studentList.addStudent(new Student(250444011, "Sude Keskin", "Software Engineering", 3.82, 68));
        studentList.addStudent(new Student(220555007, "Ahmet Demir", "Industrial Engineering", 2.74, 58));
        studentList.addStudent(new Student(260333015, "Elif Yilmaz", "Electrical Engineering", 3.15, 62));
        studentList.addStudent(new Student(250202304, "Selin Arslan", "Aerospace Engineering", 3.60, 66));

        // Remove one student from the middle of the linked list
        System.out.println("\nRemoving student with ID 220555007:");
        studentList.removeStudent(220555007);

        // Search for an existing student by ID
        System.out.println("\nSearching for student with ID 250444011:");
        Student found = studentList.findStudent(250444011);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Student not found.");
        }

        System.out.println("\nFinal Student List:");
        studentList.printList();
        System.out.println();
    }

    // Task 2 scenario: enqueue 8 course requests, process 3 in FIFO order, and show the rest
    private static void runTask2Test() {
        System.out.println("--- TASK 2: REGISTRATION QUEUE (FIFO) ---");

        RegistrationQueue regQueue = new RegistrationQueue();
        // Using a base unix timestamp and adding 1000 ms (1 sec) for each request
        long baseTime = 1798280000000L;

        regQueue.enqueue(new RegistrationRequest(250444902, "CENG201", baseTime + 1000));
        regQueue.enqueue(new RegistrationRequest(250444011, "SENG211", baseTime + 2000));
        regQueue.enqueue(new RegistrationRequest(260333015, "MAT123", baseTime + 3000));
        regQueue.enqueue(new RegistrationRequest(250202304, "PHY102", baseTime + 4000));
        regQueue.enqueue(new RegistrationRequest(250444902, "CENG203", baseTime + 5000));
        regQueue.enqueue(new RegistrationRequest(240444028, "ENG102", baseTime + 6000));
        regQueue.enqueue(new RegistrationRequest(230555042, "CENG201", baseTime + 7000));
        regQueue.enqueue(new RegistrationRequest(240202019, "SENG211", baseTime + 8000));

        // First 3 requests that entered should come out first
        System.out.println("\nDequeuing 3 registration requests:");
        for (int i = 0; i < 3; i++) {
            RegistrationRequest req = regQueue.dequeue();
            System.out.println("Dequeued: " + req);
        }

        System.out.println("\nRemaining Registration Queue (Size: " + regQueue.size() + "):");
        regQueue.printQueue();
        System.out.println();
    }

    // Task 3 scenario: push 5 course-drop records, pop 2 in LIFO order, check top, and print stack
    private static void runTask3Test() {
        System.out.println("--- TASK 3: DROP RECORD STACK (LIFO) ---");

        DropStack dropStack = new DropStack();
        long baseTime = 1798290000000L;

        dropStack.push(new DropRecord(250444902, "PHY102", baseTime + 1000));
        dropStack.push(new DropRecord(250444011, "MAT123", baseTime + 2000));
        dropStack.push(new DropRecord(260333015, "ENG102", baseTime + 3000));
        dropStack.push(new DropRecord(250202304, "SENG211", baseTime + 4000));
        dropStack.push(new DropRecord(220555007, "CENG201", baseTime + 5000));

        // The two most recently pushed drops should be popped first
        System.out.println("\nPopping 2 drop records:");
        for (int i = 0; i < 2; i++) {
            DropRecord removed = dropStack.pop();
            System.out.println("Popped: " + removed);
        }

        // Quick peek check to verify the current top without removing it
        System.out.println("\nCurrent top record (peek): " + dropStack.peek());

        System.out.println("\nRemaining Drop Stack (Top to Bottom):");
        dropStack.printStack();
        System.out.println();
    }

    // Task 4 scenario: full integration with 10 students, 5 requests, 2 drops, 4 processed, GPA sort, and undo
    private static void runTask4Test() {
        System.out.println("--- TASK 4: INTEGRATED UNIVERSITY SYSTEM ---");

        UniversitySystem uniSystem = new UniversitySystem();

        // Register 10 students across different engineering departments
        uniSystem.addStudent(new Student(250444902, "Bora Avcu", "Computer Engineering", 3.45, 64));
        uniSystem.addStudent(new Student(250444011, "Sude Keskin", "Software Engineering", 3.82, 68));
        uniSystem.addStudent(new Student(220555007, "Ahmet Demir", "Industrial Engineering", 2.74, 58));
        uniSystem.addStudent(new Student(260333015, "Elif Yilmaz", "Electrical Engineering", 3.15, 62));
        uniSystem.addStudent(new Student(250202304, "Selin Arslan", "Aerospace Engineering", 3.60, 66));
        uniSystem.addStudent(new Student(240444028, "Mert Sahin", "Computer Engineering", 2.94, 60));
        uniSystem.addStudent(new Student(230555042, "Deniz Ozturk", "Industrial Engineering", 2.40, 52));
        uniSystem.addStudent(new Student(240202019, "Kaan Aydin", "Astronautical Engineering", 3.67, 66));
        uniSystem.addStudent(new Student(230666033, "Burak Celik", "Mechanical Engineering", 2.18, 48));
        uniSystem.addStudent(new Student(250444056, "Defne Aksoy", "Software Engineering", 3.34, 64));

        // Add 5 registration requests (999999999 is not registered, used to test rejection handling)
        long reqTime = 1798300000000L;
        uniSystem.addRegistrationRequest(new RegistrationRequest(250444902, "CENG201", reqTime + 1000));
        uniSystem.addRegistrationRequest(new RegistrationRequest(250202304, "SENG211", reqTime + 2000));
        uniSystem.addRegistrationRequest(new RegistrationRequest(260333015, "MAT123", reqTime + 3000));
        uniSystem.addRegistrationRequest(new RegistrationRequest(999999999, "PHY102", reqTime + 4000));
        uniSystem.addRegistrationRequest(new RegistrationRequest(240202019, "CENG203", reqTime + 5000));

        // Add 2 course drop records into the stack
        long dropTime = 1798310000000L;
        uniSystem.addDropRecord(new DropRecord(220555007, "PHY102", dropTime + 1000));
        uniSystem.addDropRecord(new DropRecord(250444056, "CENG201", dropTime + 2000));

        // Process the first 4 requests in FIFO order (4th one should get rejected)
        System.out.println("\nProcessing 4 registration requests:");
        for (int i = 0; i < 4; i++) {
            uniSystem.processRegistrationRequest();
        }

        // Display current linked list, remaining queue, and drop stack
        uniSystem.printSystemState();

        // Sort registered students by GPA descending using Merge Sort
        System.out.println();
        uniSystem.sortAndPrintStudentsByGpa();

        // Test undoing the last dropped course (pops from stack and puts it back into the queue)
        // (Not: Son birakilan CENG201 kaydi stack'ten cikartilip tekrar kayit kuyruguna alinir)
        System.out.println("\nTesting undoLastDrop():");
        uniSystem.undoLastDrop();

        System.out.println("\nUpdated Registration Queue after undo:");
        uniSystem.getRegistrationQueue().printQueue();

        System.out.println("\nUpdated Drop Stack after undo:");
        uniSystem.getDropStack().printStack();
    }
}
