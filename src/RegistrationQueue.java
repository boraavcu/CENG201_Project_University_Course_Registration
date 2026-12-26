// Linked list based FIFO queue for course registration requests (first come, first served)
public class RegistrationQueue {

    // Internal node holding one request and a pointer to the next person in line
    private class Node {
        RegistrationRequest data;
        Node next;

        Node(RegistrationRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    // Tracking front, rear, and count lets enqueue, dequeue, and size all run in O(1)
    private Node front;
    private Node rear;
    private int count;

    // Starts with an empty queue
    public RegistrationQueue() {
        this.front = null;
        this.rear = null;
        this.count = 0;
    }

    // Adds a new registration request to the end of the queue
    public void enqueue(RegistrationRequest request) {
        if (request == null) {
            return;
        }

        Node newNode = new Node(request);

        // If nobody is waiting yet, the new node becomes both front and rear
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            // Attach to the back of the line and update rear pointer
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    // Removes and returns the oldest request waiting at the front of the queue
    public RegistrationRequest dequeue() {
        if (isEmpty()) {
            System.out.println("Registration queue is empty, nothing to process.");
            return null;
        }

        RegistrationRequest firstRequest = front.data;
        front = front.next;

        // If that was the last item in the queue, reset rear to null as well
        // (Not: Kuyruktaki son eleman da ciktiysa rear eski dugumde asili kalmasin diye null yapiyoruz)
        if (front == null) {
            rear = null;
        }
        count--;
        return firstRequest;
    }

    // Returns how many requests are waiting without traversing the list
    public int size() {
        return count;
    }

    // Checks whether there are any requests left in the queue
    public boolean isEmpty() {
        return front == null;
    }

    // Prints all waiting requests in order from front to rear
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

    // Formats the queue as a single string for the Swing GUI display panel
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
