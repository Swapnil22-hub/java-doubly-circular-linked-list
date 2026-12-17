/*
 * BTCS201 - Java Lab | Part B | Question 17
 * Split a circular linked list into two circular halves using slow and fast pointers.
 */
import java.util.Scanner;
import java.util.StringJoiner;

public class Q17_SplitCircularListIntoHalves {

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

        // slow moves 1 step, fast moves 2 steps; slow ends at the last node of the first half
        // (for odd N the first half gets the extra node)
        Node slow = head;
        Node fast = head;
        while (fast.next != head && fast.next.next != head) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node head1 = head;
        Node head2 = slow.next;

        slow.next = head1;                 // first half becomes circular

        Node last2 = head2;                // second half: find its last node
        while (last2.next != head) {
            last2 = last2.next;
        }
        last2.next = head2;                // second half becomes circular

        printCircular(head1);
        printCircular(head2);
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
