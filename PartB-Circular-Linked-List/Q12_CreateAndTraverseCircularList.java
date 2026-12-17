/*
 * BTCS201 - Java Lab | Part B | Question 12
 * Build a circular singly linked list and traverse it exactly once starting from head.
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q12_CreateAndTraverseCircularList {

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

        if (tail != null) {
            tail.next = head;              // last node points back to head
        }

        printCircular(head);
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
        } while (cur != head);             // stop when we come back to head
        System.out.println(sj);
    }
}
