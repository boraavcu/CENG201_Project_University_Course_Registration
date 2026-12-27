// Bora Avcu - 250444902
// Linked-list based FIFO queue for course registration requests
public class RegistrationQueue {

    private class Node {
        RegistrationRequest data;
        Node next;

        Node(RegistrationRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    // Keeping both front and rear pointers + count gives O(1) enqueue, dequeue, and size
    private Node front;
    private Node rear;
    private int count;

    public RegistrationQueue() {
        this.front = null;
        this.rear = null;
        this.count = 0;
    }

    // Adds a request to the back of the queue in O(1)
    public void enqueue(RegistrationRequest request) {
        if (request == null) {
            return;
        }

        Node newNode = new Node(request);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    // Removes and returns the earliest request from the front in O(1)
    public RegistrationRequest dequeue() {
        if (isEmpty()) {
            System.out.println("Registration queue is empty, nothing to process.");
            return null;
        }

        RegistrationRequest firstRequest = front.data;
        front = front.next;

        // If the queue just became empty, clear rear as well
        if (front == null) {
            rear = null;
        }
        count--;
        return firstRequest;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Registration queue is empty.");
            return;
        }

        Node temp = front;
        int pos = 1;
        while (temp != null) {
            System.out.println(pos + ". " + temp.data);
            pos++;
            temp = temp.next;
        }
    }

    // Returns formatted queue text for UniversityGUI
    public String formatQueue() {
        if (isEmpty()) {
            return "Registration queue is empty.\n";
        }

        StringBuilder sb = new StringBuilder();
        Node temp = front;
        int pos = 1;
        while (temp != null) {
            sb.append(pos).append(". ").append(temp.data.toString()).append("\n");
            pos++;
            temp = temp.next;
        }
        return sb.toString();
    }
}
