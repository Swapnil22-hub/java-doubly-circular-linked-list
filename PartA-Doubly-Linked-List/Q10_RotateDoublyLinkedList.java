/*
 * BTCS201 - Java Lab | Part A | Question 10
 * Rotate a Doubly Linked List counter-clockwise (to the left) by K nodes, changing only references.
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q10_RotateDoublyLinkedList {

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

        int k = sc.nextInt();

        // find the K-th node (the last node of the part that moves to the end)
        Node kth = head;
        for (int i = 1; i < k; i++) {
            kth = kth.next;
        }

        Node newHead = kth.next;
        if (newHead != null) {             // if K == N, the list stays the same
            Node oldTail = getTail(head);

            kth.next = null;               // cut after the K-th node
            newHead.prev = null;           // (K+1)-th node is the new head
            oldTail.next = head;           // old tail links to old head
            head.prev = oldTail;
            head = newHead;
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
