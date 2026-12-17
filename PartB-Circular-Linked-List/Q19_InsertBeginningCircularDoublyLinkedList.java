/*
 * BTCS201 - Java Lab | Part B | Question 19
 * Insert at the beginning of a circular doubly linked list, using head.prev to reach the last node.
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q19_InsertBeginningCircularDoublyLinkedList {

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

        // build the circular doubly linked list, inserting each value at the end
        Node head = null;
        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());
            if (head == null) {
                newNode.next = newNode;    // single node points to itself both ways
                newNode.prev = newNode;
                head = newNode;
            } else {
                Node last = head.prev;     // last node is directly head.prev
                newNode.prev = last;
                newNode.next = head;
                last.next = newNode;
                head.prev = newNode;
            }
        }

        int x = sc.nextInt();

        // insert X at the beginning, updating all four references
        Node newNode = new Node(x);
        if (head == null) {
            newNode.next = newNode;
            newNode.prev = newNode;
        } else {
            Node last = head.prev;
            newNode.prev = last;
            newNode.next = head;
            last.next = newNode;
            head.prev = newNode;
        }
        head = newNode;

        // head -> ... -> head using next
        StringJoiner forward = new StringJoiner(" ");
        Node cur = head;
        do {
            forward.add(String.valueOf(cur.data));
            cur = cur.next;
        } while (cur != head);
        System.out.println(forward);

        // head.prev -> ... -> head.prev using prev
        StringJoiner backward = new StringJoiner(" ");
        Node tail = head.prev;
        cur = tail;
        do {
            backward.add(String.valueOf(cur.data));
            cur = cur.prev;
        } while (cur != tail);
        System.out.println(backward);
    }
}
