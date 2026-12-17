/*
 * BTCS201 - Java Lab | Part B | Question 18
 * Reverse a circular singly linked list in place so it stays circular.
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q18_ReverseCircularLinkedList {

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

        Node oldHead = head;
        Node last = getLast(head);
        last.next = null;                  // temporarily break the circle

        // standard in-place reversal of a singly linked list
        Node prev = null;
        Node cur = head;
        while (cur != null) {
            Node nextNode = cur.next;
            cur.next = prev;
            prev = cur;
            cur = nextNode;
        }

        // prev is now the new head (the old last node)
        head = prev;
        oldHead.next = head;               // old head is now the last node: point it to new head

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
