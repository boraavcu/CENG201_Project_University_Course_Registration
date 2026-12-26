// Singly linked list written from scratch to store registered students
public class StudentList {

    // Each node holds one Student object and points to the next student in the list
    private class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
            this.next = null;
        }
    }

    // Points to the first student in the list
    private Node head;

    // Creates an empty student list
    public StudentList() {
        this.head = null;
    }

    // Appends a new student to the end of the list (takes O(n) since we walk to the tail)
    public void addStudent(Student s) {
        if (s == null) {
            return;
        }

        Node newNode = new Node(s);

        // If the list has no students yet, this node becomes the head
        if (head == null) {
            head = newNode;
            return;
        }

        // Move through the list until we reach the last node
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Searches for a student by ID and removes their node from the chain (O(n))
    public boolean removeStudent(int id) {
        if (head == null) {
            System.out.println("Cannot remove: student list is empty.");
            return false;
        }

        // If the target student is at the head, just move head to the second node
        if (head.data.getStudentId() == id) {
            head = head.next;
            System.out.println("Removed student with ID: " + id);
            return true;
        }

        // Stop one node BEFORE the target so we can bypass it safely
        // (Not: Silinecek dugumden bir oncekinde duruyoruz ki aradaki bagi koparmadan atlayabilelim)
        Node temp = head;
        while (temp.next != null && temp.next.data.getStudentId() != id) {
            temp = temp.next;
        }

        // Reached the end without finding a matching ID
        if (temp.next == null) {
            System.out.println("Student with ID " + id + " not found.");
            return false;
        }

        // Link previous node directly to the node after the deleted one
        temp.next = temp.next.next;
        System.out.println("Removed student with ID: " + id);
        return true;
    }

    // Walks through the list linearly to find a student by ID (O(n))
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

    // Counts total students currently stored in the linked list
    public int getSize() {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    // Copies linked list elements into a standard array so Merge Sort can work with indexes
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

    // Sorts all students from highest GPA to lowest GPA using Merge Sort (O(n log n))
    public void sortByGpa() {
        // Nothing to sort if there are 0 or 1 students
        if (head == null || head.next == null) {
            return;
        }

        Student[] students = toArray();
        mergeSort(students, 0, students.length - 1);

        // Write the sorted Student references back into our existing linked list nodes
        // (Not: Diziyi siraladiktan sonra elemanlari sirayla tekrar Linked List dugumlerine yerlestiriyoruz)
        Node temp = head;
        int idx = 0;
        while (temp != null) {
            temp.data = students[idx];
            idx++;
            temp = temp.next;
        }
    }

    // Recursive divide step: splits the array into two halves until each piece has 1 item
    // (Not: Base case left >= right oldugunda tek eleman kalmis demektir, bolme durur)
    private void mergeSort(Student[] arr, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = (left + right) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    // Merges two already-sorted halves back into arr in descending GPA order
    // (Not: Sol ve sag yariyi gecici dizilere kopyalayip yuksek GPA onde olacak sekilde birlestiriyoruz)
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

        // Compare GPAs and place the higher one first (>= keeps original order if GPAs tie)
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

        // Copy remaining items from left half if any are left
        while (i < leftLen) {
            arr[k] = leftPart[i];
            i++;
            k++;
        }

        // Copy remaining items from right half if any are left
        while (j < rightLen) {
            arr[k] = rightPart[j];
            j++;
            k++;
        }
    }

    // Prints every registered student from head to the end of the list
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

    // Builds a single string representation of the student list for UniversityGUI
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
