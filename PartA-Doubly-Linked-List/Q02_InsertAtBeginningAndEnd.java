/*
 * BTCS201 - Java Lab | Part A | Question 2
 * Insert a node with value X at the beginning and Y at the end of a Doubly Linked List.
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q02_InsertAtBeginningAndEnd {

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
        int y = sc.nextInt();

        // Insert X at the beginning
        Node first = new Node(x);
        if (head == null) {
            head = first;
            tail = first;
        } else {
            first.next = head;
            head.prev = first;
            head = first;
        }

        // Insert Y at the end
        Node last = new Node(y);
        last.prev = tail;
        tail.next = last;
        tail = last;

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
