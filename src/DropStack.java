// Singly linked list based stack for course drop history (LIFO: last dropped course stays on top)
public class DropStack {

    // Internal node class; each node keeps a DropRecord and links to the one below it
    private class Node {
        DropRecord data;
        Node next;

        Node(DropRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    // Points to the latest drop record added to the stack
    private Node top;

    public DropStack() {
        this.top = null;
    }

    // Adds a new drop record to the top in constant time O(1)
    public void push(DropRecord record) {
        if (record == null) {
            return;
        }

        // Link the new node to the current top, then move top up to the new node.
        // Yeni dugum once eski top'a baglanir, sonra top yeni dugume kaydirilir.
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
    }

    // Removes and returns the latest drop record from the top (O(1))
    public DropRecord pop() {
        if (isEmpty()) {
            System.out.println("Drop stack is empty, nothing to pop.");
            return null;
        }

        // Save top data before moving top to the next node below it
        DropRecord poppedRecord = top.data;
        top = top.next;
        return poppedRecord;
    }

    // Lets us check the most recent drop without removing it from the stack
    public DropRecord peek() {
        if (isEmpty()) {
            System.out.println("Drop stack is empty.");
            return null;
        }
        return top.data;
    }

    // Quick helper to avoid writing "top == null" everywhere
    public boolean isEmpty() {
        return top == null;
    }

    // Traverses from top to bottom and prints all drop records to console
    public void printStack() {
        if (isEmpty()) {
            System.out.println("Drop stack is empty.");
            return;
        }

        Node temp = top;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    // Builds a single text block of the stack so UniversityGUI can display it
    public String formatStack() {
        if (isEmpty()) {
            return "Drop stack is empty.\n";
        }

        StringBuilder sb = new StringBuilder();
        Node temp = top;
        while (temp != null) {
            sb.append(temp.data.toString()).append("\n");
            temp = temp.next;
        }
        return sb.toString();
    }
}
