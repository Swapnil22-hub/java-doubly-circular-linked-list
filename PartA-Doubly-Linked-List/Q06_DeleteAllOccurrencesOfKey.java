/*
 * BTCS201 - Java Lab | Part A | Question 6
 * Delete every node whose value equals X from a Doubly Linked List.
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q06_DeleteAllOccurrencesOfKey {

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

        int x = sc.nextInt();

        Node cur = head;
        while (cur != null) {
            Node nextNode = cur.next;      // save next before unlinking cur
            if (cur.data == x) {
                if (cur.prev != null) {
                    cur.prev.next = cur.next;
                } else {
                    head = cur.next;       // deleting the head
                }
                if (cur.next != null) {
                    cur.next.prev = cur.prev;
                }
            }
            cur = nextNode;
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
