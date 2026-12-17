/*
 * BTCS201 - Java Lab | Part A | Question 1
 * Create a Doubly Linked List and print it in both directions.
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q01_CreateAndPrintDoublyLinkedList {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        // insert every value at the end so the order matches the input
        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());
            if (head == null) {
                head = newNode;
            } else {
                newNode.prev = tail;   // new node points back to the old last node
                tail.next = newNode;   // old last node points forward to the new node
            }
            tail = newNode;
        }

        printForward(head);
        printBackward(tail);
    }

    static void printForward(Node head) {
        StringJoiner sj = new StringJoiner(" ");
        for (Node cur = head; cur != null; cur = cur.next) {
            sj.add(String.valueOf(cur.data));
        }
        System.out.println(sj);
    }

    static void printBackward(Node tail) {
        StringJoiner sj = new StringJoiner(" ");
        for (Node cur = tail; cur != null; cur = cur.prev) {
            sj.add(String.valueOf(cur.data));
        }
        System.out.println(sj);
    }
}
