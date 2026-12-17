/*
 * BTCS201 - Java Lab | Part A | Question 3
 * Insert a node with value X just after the node at index P (head is index 0).
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q03_InsertAfterPosition {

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
        int p = sc.nextInt();

        // walk to the node at index P
        Node nodeP = head;
        for (int i = 0; i < p; i++) {
            nodeP = nodeP.next;
        }

        Node inserted = new Node(x);
        inserted.prev = nodeP;
        inserted.next = nodeP.next;
        if (nodeP.next != null) {
            nodeP.next.prev = inserted;
        } else {
            tail = inserted;          // nodeP was the last node
        }
        nodeP.next = inserted;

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
