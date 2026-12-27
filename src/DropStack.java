// Bora Avcu - 250444902
// Linked-list based LIFO stack for course-drop records
public class DropStack {

    private class Node {
        DropRecord data;
        Node next;

        Node(DropRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    public DropStack() {
        this.top = null;
    }

    // Pushes a drop record onto the top of the stack in O(1)
    public void push(DropRecord record) {
        if (record == null) {
            return;
        }

        // Link new node to current top first, then move top up
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
    }

    // Removes and returns the most recent drop record in O(1)
    public DropRecord pop() {
        if (isEmpty()) {
            System.out.println("Drop stack is empty, nothing to pop.");
            return null;
        }

        DropRecord poppedRecord = top.data;
        top = top.next;
        return poppedRecord;
    }

    // Returns the top record without removing it - O(1)
    public DropRecord peek() {
        if (isEmpty()) {
            System.out.println("Drop stack is empty.");
            return null;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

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

    // Returns formatted stack text for UniversityGUI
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
