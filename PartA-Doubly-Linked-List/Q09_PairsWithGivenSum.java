/*
 * BTCS201 - Java Lab | Part A | Question 9
 * Find all pairs in a sorted Doubly Linked List whose values add up to T (two pointers).
 */
import java.util.Scanner;

public class Q09_PairsWithGivenSum {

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

        int t = sc.nextInt();

        Node left = head;
        Node right = tail;
        boolean found = false;

        while (left != null && right != null && left != right && right.next != left) {
            int sum = left.data + right.data;
            if (sum == t) {
                System.out.println(left.data + " " + right.data);
                found = true;
                left = left.next;
                right = right.prev;
            } else if (sum < t) {
                left = left.next;          // need a bigger sum
            } else {
                right = right.prev;        // need a smaller sum
            }
        }

        if (!found) {
            System.out.println(-1);
        }
    }
}
