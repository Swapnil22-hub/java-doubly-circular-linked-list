/*
 * BTCS201 - Java Lab | Part A | Question 11
 * Browser history using a Doubly Linked List: visit, back S and forward S operations.
 */
import java.util.Scanner;

public class Q11_DesignBrowserHistory {

    static class Page {
        String url;
        Page prev;
        Page next;

        Page(String url) {
            this.url = url;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String homepage = sc.next();
        int q = sc.nextInt();

        Page current = new Page(homepage);

        for (int i = 0; i < q; i++) {
            String op = sc.next();

            if (op.equals("visit")) {
                String url = sc.next();
                Page newPage = new Page(url);
                // overwriting current.next drops all forward history
                current.next = newPage;
                newPage.prev = current;
                current = newPage;

            } else if (op.equals("back")) {
                int steps = sc.nextInt();
                while (steps > 0 && current.prev != null) {
                    current = current.prev;
                    steps--;
                }
                System.out.println(current.url);

            } else if (op.equals("forward")) {
                int steps = sc.nextInt();
                while (steps > 0 && current.next != null) {
                    current = current.next;
                    steps--;
                }
                System.out.println(current.url);
            }
        }
    }
}
