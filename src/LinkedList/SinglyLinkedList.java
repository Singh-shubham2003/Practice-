package LinkedList;

public class SinglyLinkedList {

    // Node structure
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;   // starting point of list

    // 1️⃣ Insert at specific position (0-based index)
    public void insertAtPosition(int data, int pos) {
        Node newNode = new Node(data);

        // Insert at beginning
        if (pos == 0) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node temp = head;
        for (int i = 0; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Position out of range");
            return;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    // 2️⃣ Delete by value
    public void deleteByValue(int value) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        // If head node needs to be deleted
        if (head.data == value) {
            head = head.next;
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.data != value) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Value not found");
        } else {
            temp.next = temp.next.next;
        }
    }

    // 3️⃣ Count total nodes
    public int countNodes() {
        int count = 0;
        Node temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }

    // 4️⃣ Find middle element (Slow & Fast pointer)
    public int findMiddle() {
        if (head == null) {
            System.out.println("List is empty");
            return -1;
        }

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;        // move 1 step
            fast = fast.next.next;  // move 2 steps
        }

        return slow.data;  // slow will be at middle
    }

    // 5️⃣ Reverse the linked list
    public void reverse() {
        Node prev = null;
        Node curr = head;
        Node next = null;

        while (curr != null) {
            next = curr.next;   // store next
            curr.next = prev;   // reverse link
            prev = curr;        // move prev
            curr = next;        // move curr
        }

        head = prev;  // new head
    }

    // Utility: Display list
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Main method to test
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        // Create initial list: 10 -> 20 -> 30 -> 40 -> null
        list.insertAtPosition(10, 0);
        list.insertAtPosition(20, 1);
        list.insertAtPosition(30, 2);
        list.insertAtPosition(40, 3);

        System.out.print("Initial List: ");
        list.display();

        // Insert at position
        list.insertAtPosition(25, 2);
        System.out.print("After Insert at pos 2: ");
        list.display();

        // Delete by value
        list.deleteByValue(30);
        System.out.print("After Deleting 30: ");
        list.display();

        // Count nodes
        System.out.println("Total Nodes: " + list.countNodes());

        // Find middle
        System.out.println("Middle Element: " + list.findMiddle());

        // Reverse list
        list.reverse();
        System.out.print("Reversed List: ");
        list.display();
    }
}

