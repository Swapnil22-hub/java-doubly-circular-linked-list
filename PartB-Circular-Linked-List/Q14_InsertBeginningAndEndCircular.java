/*
 * BTCS201 - Java Lab | Part B | Question 14
 * Insert X at the beginning and Y at the end of a circular linked list, keeping it circular.
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q14_InsertBeginningAndEndCircular {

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
        tail.next = head;                  // make the list circular

        int x = sc.nextInt();
        int y = sc.nextInt();

        Node last = getLast(head);

        // Insert X at the beginning
        Node front = new Node(x);
        front.next = head;
        last.next = front;                 // last node now points to the new head
        head = front;

        // Insert Y at the end (after the old last node, before the head)
        Node back = new Node(y);
        back.next = head;
        last.next = back;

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
