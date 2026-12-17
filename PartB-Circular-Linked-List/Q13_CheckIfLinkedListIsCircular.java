/*
 * BTCS201 - Java Lab | Part B | Question 13
 * Build a singly linked list (C = 1 makes it circular) and check circularity by traversal.
 */
import java.util.Scanner;

public class Q13_CheckIfLinkedListIsCircular {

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

        int c = sc.nextInt();
        if (c == 1 && tail != null) {
            tail.next = head;              // connect last node back to head
        }

        // Check without looking at C: start from the second node and walk
        // until we reach null (not circular) or come back to head (circular)
        boolean circular = false;
        if (head != null) {
            Node cur = head.next;
            while (cur != null && cur != head) {
                cur = cur.next;
            }
            circular = (cur == head);
        }

        System.out.println(circular ? "Yes" : "No");
    }
}
