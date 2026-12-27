// Bora Avcu - 250444902
// Custom singly linked list for registered students + Merge Sort by GPA
public class StudentList {

    private class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    public StudentList() {
        this.head = null;
    }

    // Inserts at the end of the list; O(n) since we only keep head and traverse to the last node
    public void addStudent(Student s) {
        if (s == null) {
            return;
        }

        Node newNode = new Node(s);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Removes the student matching the given ID; O(n) in general case
    public boolean removeStudent(int id) {
        if (head == null) {
            System.out.println("Cannot remove: student list is empty.");
            return false;
        }

        // Special case: student to delete is at the head
        if (head.data.getStudentId() == id) {
            head = head.next;
            System.out.println("Removed student with ID: " + id);
            return true;
        }

        // Stop at the node right before the target so we can relink temp.next
        Node temp = head;
        while (temp.next != null && temp.next.data.getStudentId() != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Student with ID " + id + " not found.");
            return false;
        }

        temp.next = temp.next.next;
        System.out.println("Removed student with ID: " + id);
        return true;
    }

    // Linear search by student ID - O(n)
    public Student findStudent(int id) {
        Node temp = head;
        while (temp != null) {
            if (temp.data.getStudentId() == id) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }

    public int getSize() {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    // Copies nodes into an array so mergeSort can split by index
    public Student[] toArray() {
        int size = getSize();
        Student[] studentsArray = new Student[size];
        Node temp = head;
        int idx = 0;
        while (temp != null) {
            studentsArray[idx] = temp.data;
            idx++;
            temp = temp.next;
        }
        return studentsArray;
    }

    // Sorts students by GPA from highest to lowest using Merge Sort - O(n log n)
    public void sortByGpa() {
        if (head == null || head.next == null) {
            return;
        }

        Student[] students = toArray();
        mergeSort(students, 0, students.length - 1);

        // Put sorted references back into the existing linked list nodes
        Node temp = head;
        int idx = 0;
        while (temp != null) {
            temp.data = students[idx];
            idx++;
            temp = temp.next;
        }
    }

    private void mergeSort(Student[] arr, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = (left + right) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    // Merges left and right sorted subarrays in descending GPA order
    private void merge(Student[] arr, int left, int mid, int right) {
        int leftLen = mid - left + 1;
        int rightLen = right - mid;

        Student[] leftPart = new Student[leftLen];
        Student[] rightPart = new Student[rightLen];

        for (int i = 0; i < leftLen; i++) {
            leftPart[i] = arr[left + i];
        }
        for (int j = 0; j < rightLen; j++) {
            rightPart[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        // Using >= keeps Merge Sort stable when two students have equal GPA
        while (i < leftLen && j < rightLen) {
            if (leftPart[i].getGpa() >= rightPart[j].getGpa()) {
                arr[k] = leftPart[i];
                i++;
            } else {
                arr[k] = rightPart[j];
                j++;
            }
            k++;
        }

        while (i < leftLen) {
            arr[k] = leftPart[i];
            i++;
            k++;
        }

        while (j < rightLen) {
            arr[k] = rightPart[j];
            j++;
            k++;
        }
    }

    public void printList() {
        if (head == null) {
            System.out.println("Student list is empty.");
            return;
        }

        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    // Returns formatted list text for UniversityGUI
    public String formatList() {
        if (head == null) {
            return "Student list is empty.\n";
        }

        StringBuilder sb = new StringBuilder();
        Node temp = head;
        while (temp != null) {
            sb.append(temp.data.toString()).append("\n");
            temp = temp.next;
        }
        return sb.toString();
    }
}
