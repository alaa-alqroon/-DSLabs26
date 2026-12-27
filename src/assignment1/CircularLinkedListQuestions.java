package assignment1;

public class CircularLinkedListQuestions {
    // Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }


    // Q13: Insert a node at a specific position in a circular linked list
    public static Node insertAtPosition(Node head, int data, int position) {

        if (position < 0) {
            return head;
        }

        Node newNode = new Node(data);

        // Insert into an empty list
        if (head == null) {

            if (position == 0) {
                newNode.next = newNode;
                return newNode;
            }

            return head;
        }

        // Insert at the beginning
        if (position == 0) {

            Node last = head;

            while (last.next != head) {
                last = last.next;
            }

            newNode.next = head;
            last.next = newNode;

            return newNode;
        }

        Node current = head;

        for (int i = 0; i < position - 1; i++) {

            if (current.next == head) {
                return head;
            }

            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;

        return head;
    }


    // Q15: Search for an element in a circular linked list
    public static int search(Node head, int value) {

        if (head == null) {
            return -1;
        }

        Node current = head;
        int position = 0;

        do {

            if (current.data == value) {
                return position;
            }

            current = current.next;
            position++;

        } while (current != head);

        return -1;
    }


    // Print circular linked list
    public static void printList(Node head) {

        if (head == null) {
            System.out.println("Empty List");
            return;
        }

        Node current = head;

        do {

            System.out.print(current.data + " -> ");

            current = current.next;

        } while (current != head);

        System.out.println("(Back to Head)");
    }


    // Main method for testing
    public static void main(String[] args) {

        Node head = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        head.next = second;
        second.next = third;
        third.next = head;

        System.out.println("Original Circular Linked List:");
        printList(head);


        // Testing Q13
        head = insertAtPosition(head, 15, 1);

        System.out.println("Q13 - After Insertion:");
        printList(head);


        // Testing Q15
        System.out.println("Q15 - Position of 30: "
                + search(head, 30));

        System.out.println("Position of 100: "
                + search(head, 100));
    }

}
