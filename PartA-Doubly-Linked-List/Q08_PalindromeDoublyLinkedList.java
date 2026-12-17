/*
 * BTCS201 - Java Lab | Part A | Question 8
 * Check whether a Doubly Linked List is a palindrome using two pointers (head and tail).
 */
import java.util.Scanner;

public class Q08_PalindromeDoublyLinkedList {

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

        Node left = head;
        Node right = tail;
        boolean isPalindrome = true;

        // stop when the pointers meet, or when they have crossed (right.next == left)
        while (left != null && right != null && left != right && right.next != left) {
            if (left.data != right.data) {
                isPalindrome = false;
                break;
            }
            left = left.next;
            right = right.prev;
        }

        System.out.println(isPalindrome ? "Yes" : "No");
    }
}
