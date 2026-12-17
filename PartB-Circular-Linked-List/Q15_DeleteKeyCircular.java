/*
 * BTCS201 - Java Lab | Part B | Question 15
 * Delete the first node with value X from a circular linked list. Print "Empty" if nothing remains.
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q15_DeleteKeyCircular {

    static class Node {
        int data;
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
                tail.next = newNode;
            }
            tail = newNode;
        }
        tail.next = head;

        int x = sc.nextInt();

        if (head != null) {
            if (head.data == x) {
                if (head.next == head) {
                    head = null;                   // the only node was deleted
                } else {
                    getLast(head).next = head.next; // last node skips the old head
                    head = head.next;               // next node becomes the new head
                }
            } else {
                Node prev = head;
                Node cur = head.next;
                while (cur != head) {
                    if (cur.data == x) {
                        prev.next = cur.next;       // unlink the first match
                        break;
                    }
                    prev = cur;
                    cur = cur.next;
                }
            }
        }

        printCircular(head);
    }

    static Node getLast(Node head) {
        Node cur = head;
        while (cur.next != head) {
            cur = cur.next;
        }
        return cur;
    }

    static void printCircular(Node head) {
        if (head == null) {
            System.out.println("Empty");
            return;
        }
        StringJoiner sj = new StringJoiner(" ");
        Node cur = head;
        do {
            sj.add(String.valueOf(cur.data));
            cur = cur.next;
        } while (cur != head);
        System.out.println(sj);
    }
}
