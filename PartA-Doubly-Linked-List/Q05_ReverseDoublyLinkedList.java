/*
 * BTCS201 - Java Lab | Part A | Question 5
 * Reverse a Doubly Linked List in place by swapping prev and next of every node.
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q05_ReverseDoublyLinkedList {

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
        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());
            if (head == null) {
                head = newNode;
            } else {
                newNode.prev = tail;
                tail.next = newNode;
            }
            tail = newNode;
        }

        Node oldHead = head;          // becomes the new tail after reversing
        Node cur = head;
        Node newHead = null;

        while (cur != null) {
            Node nextNode = cur.next;
            cur.next = cur.prev;      // swap the two references
            cur.prev = nextNode;
            newHead = cur;            // last node visited is the new head
            cur = nextNode;
        }
        head = newHead;

        printForward(head);
        printBackward(oldHead);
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
