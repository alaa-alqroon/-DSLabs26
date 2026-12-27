package assignment1;

public class SinglyLinkedListQuestions {
    // Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }


    // Q5: Write a function to concatenate two linked lists
    public static Node concatenate(Node head1, Node head2) {

        if (head1 == null) {
            return head2;
        }

        Node current = head1;

        while (current.next != null) {
            current = current.next;
        }

        current.next = head2;

        return head1;
    }


    // Q7: Search for an element in singly linked list and return its position
    public static int search(Node head, int value) {

        Node current = head;
        int position = 0;

        while (current != null) {

            if (current.data == value) {
                return position;
            }

            current = current.next;
            position++;
        }

        return -1;
    }


    // Q9: Remove at specific position from singly linked list
    public static Node removeAtPosition(Node head, int position) {

        if (head == null || position < 0) {
            return head;
        }

        if (position == 0) {
            return head.next;
        }

        Node current = head;

        for (int i = 0; i < position - 1; i++) {

            if (current.next == null) {
                return head;
            }

            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
        }

        return head;
    }


    // Print linked list
    public static void printList(Node head) {

        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }


    // Main method for testing
    public static void main(String[] args) {

        // Testing Q5
        Node list1 = new Node(10);
        list1.next = new Node(20);
        list1.next.next = new Node(30);

        Node list2 = new Node(40);
        list2.next = new Node(50);

        Node combined = concatenate(list1, list2);

        System.out.println("Q5 - Concatenated List:");
        printList(combined);


        // Testing Q7
        System.out.println("Q7 - Position of 30: "
                + search(combined, 30));


        // Testing Q9
        combined = removeAtPosition(combined, 2);

        System.out.println("Q9 - List after removing position 2:");
        printList(combined);
    }

}
