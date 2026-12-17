/*
 * BTCS201 - Java Lab | Part A | Question 4
 * Delete the K-th node (1-indexed) of a Doubly Linked List. Print "Empty" if nothing remains.
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q04_DeleteAtPosition {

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

        int k = sc.nextInt();

        if (k == 1) {
            head = head.next;                 // move head to the second node
            if (head != null) {
                head.prev = null;             // new head has no previous node
            }
        } else {
            Node cur = head;
            for (int i = 1; i < k; i++) {     // cur is now the K-th node
                cur = cur.next;
            }
            cur.prev.next = cur.next;         // link previous node to next node
            if (cur.next != null) {
                cur.next.prev = cur.prev;     // and next node back to previous node
            }
        }

        if (head == null) {
            System.out.println("Empty");
            return;
        }

        printForward(head);
        printBackward(getTail(head));
    }

    static Node getTail(Node head) {
        Node cur = head;
        while (cur != null && cur.next != null) {
            cur = cur.next;
        }
        return cur;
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
