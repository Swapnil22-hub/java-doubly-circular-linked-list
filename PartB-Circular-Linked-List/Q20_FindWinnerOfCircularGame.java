/*
 * BTCS201 - Java Lab | Part B | Question 20
 * Josephus-style circular game simulated with a circular linked list.
 */
import java.util.Scanner;

public class Q20_FindWinnerOfCircularGame {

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
        int k = sc.nextInt();

        // build circular list 1 -> 2 -> ... -> N -> 1
        Node head = new Node(1);
        Node tail = head;
        for (int i = 2; i <= n; i++) {
            tail.next = new Node(i);
            tail = tail.next;
        }
        tail.next = head;

        // p always stays just BEFORE the friend who starts the next count
        Node p = tail;                     // friend N sits right before friend 1
        while (p.next != p) {              // stop when only one friend is left
            for (int i = 1; i < k; i++) {
                p = p.next;                // after this, p.next is the K-th counted friend
            }
            p.next = p.next.next;          // that friend leaves the circle
        }

        System.out.println(p.data);
    }
}
