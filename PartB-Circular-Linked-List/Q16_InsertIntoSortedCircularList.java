/*
 * BTCS201 - Java Lab | Part B | Question 16
 * Insert X into a sorted circular linked list so that it stays sorted and circular.
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q16_InsertIntoSortedCircularList {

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
        Node newNode = new Node(x);

        if (head == null) {
            newNode.next = newNode;
            head = newNode;
        } else if (x < head.data) {
            // new node becomes the head and the last node must point to it
            Node last = getLast(head);
            newNode.next = head;
            last.next = newNode;
            head = newNode;
        } else {
            // find the last node whose value is <= x, then insert after it
            Node cur = head;
            while (cur.next != head && cur.next.data < x) {
                cur = cur.next;
            }
            newNode.next = cur.next;
            cur.next = newNode;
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
