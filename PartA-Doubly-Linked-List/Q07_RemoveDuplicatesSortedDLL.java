/*
 * BTCS201 - Java Lab | Part A | Question 7
 * Remove duplicates from a sorted Doubly Linked List so each value appears once.
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q07_RemoveDuplicatesSortedDLL {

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

        // equal values are adjacent, so compare each node with the next one
        Node cur = head;
        while (cur != null && cur.next != null) {
            if (cur.data == cur.next.data) {
                Node dup = cur.next;
                cur.next = dup.next;          // unlink the duplicate
                if (dup.next != null) {
                    dup.next.prev = cur;
                }
            } else {
                cur = cur.next;
            }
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
