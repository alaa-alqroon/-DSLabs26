package assignment1;

public class DoublyLinkedListQuestions {
    // Node class
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }


    // Q11: Traverse a doubly linked list in reverse and print all elements
    public static void reverseTraverse(Node head) {

        if (head == null) {
            return;
        }

        Node current = head;

        // Move to the last node
        while (current.next != null) {
            current = current.next;
        }

        // Print elements in reverse order
        while (current != null) {

            System.out.print(current.data + " ");

            current = current.prev;
        }

        System.out.println();
    }


    // Main method for testing
    public static void main(String[] args) {

        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        Node fourth = new Node(40);

        first.next = second;

        second.prev = first;
        second.next = third;

        third.prev = second;
        third.next = fourth;

        fourth.prev = third;

        System.out.println("Q11 - Reverse Traversal:");

        reverseTraverse(first);
    }

}
