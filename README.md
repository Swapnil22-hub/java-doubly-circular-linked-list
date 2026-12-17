# BTCS201 Java Lab: Doubly & Circular Linked Lists

Java solutions for the **Doubly and Circular Linked List** worksheet (20 questions) from the BTCS201 Java Programming lab.

**Author:** [Swapnil Shende](https://github.com/Swapnil22-hub)

## Repository Structure

```
BTCS201-Java-Linked-List-Lab/
├── PartA-Doubly-Linked-List/      # Q1 to Q11
├── PartB-Circular-Linked-List/    # Q12 to Q20
├── .gitignore
└── README.md
```

## Questions

### Part A: Doubly Linked List

| # | Problem | File |
|---|---------|------|
| 1 | Create a DLL and print it in both directions | `Q01_CreateAndPrintDoublyLinkedList.java` |
| 2 | Insert at the beginning and at the end | `Q02_InsertAtBeginningAndEnd.java` |
| 3 | Insert after a given position | `Q03_InsertAfterPosition.java` |
| 4 | Delete the node at position K | `Q04_DeleteAtPosition.java` |
| 5 | Reverse a doubly linked list | `Q05_ReverseDoublyLinkedList.java` |
| 6 | Delete all occurrences of a key | `Q06_DeleteAllOccurrencesOfKey.java` |
| 7 | Remove duplicates from a sorted DLL | `Q07_RemoveDuplicatesSortedDLL.java` |
| 8 | Check if a DLL is a palindrome | `Q08_PalindromeDoublyLinkedList.java` |
| 9 | Find pairs with a given sum | `Q09_PairsWithGivenSum.java` |
| 10 | Rotate a DLL by K nodes | `Q10_RotateDoublyLinkedList.java` |
| 11 | Design browser history | `Q11_DesignBrowserHistory.java` |

### Part B: Circular Linked List

| # | Problem | File |
|---|---------|------|
| 12 | Create a circular list and traverse it | `Q12_CreateAndTraverseCircularList.java` |
| 13 | Check if a linked list is circular | `Q13_CheckIfLinkedListIsCircular.java` |
| 14 | Insert at the beginning and at the end | `Q14_InsertBeginningAndEndCircular.java` |
| 15 | Delete the first node with a given key | `Q15_DeleteKeyCircular.java` |
| 16 | Insert into a sorted circular list | `Q16_InsertIntoSortedCircularList.java` |
| 17 | Split a circular list into two halves | `Q17_SplitCircularListIntoHalves.java` |
| 18 | Reverse a circular linked list | `Q18_ReverseCircularLinkedList.java` |
| 19 | Insert at the beginning of a circular DLL | `Q19_InsertBeginningCircularDoublyLinkedList.java` |
| 20 | Find the winner of the circular game (Josephus) | `Q20_FindWinnerOfCircularGame.java` |

## Approach

- Every node stores `data` and references to its neighbours (`prev` and `next` for doubly linked lists, `next` only for singly linked lists). The solutions use only node references, with no built-in `LinkedList` and no arrays.
- **Two pointers:** Q7 (duplicates), Q8 (palindrome) and Q9 (pair sum) move pointers from both ends or from one end.
- **Slow and fast pointers:** Q17 finds the middle of a circular list.
- **Circular traversal:** loops use `do { ... } while (cur != head);` so each node is visited exactly once.
- **Josephus simulation:** Q20 removes one node per round from a circular list until one remains.

## How to Compile and Run

Requires **Java 8 or above**.

```bash
cd PartA-Doubly-Linked-List
javac Q01_CreateAndPrintDoublyLinkedList.java
java Q01_CreateAndPrintDoublyLinkedList
```

Input is read from standard input, so you can type it or redirect it from a file:

```bash
java Q01_CreateAndPrintDoublyLinkedList < input.txt
```

**Example (Q1)**

Input:
```
5
10 20 30 40 50
```

Output:
```
10 20 30 40 50
50 40 30 20 10
```

## Continuous Integration

GitHub Actions automatically compiles all 20 Java files across `PartA-Doubly-Linked-List` and `PartB-Circular-Linked-List` and runs smoke tests on every push and pull request to `main` via [`.github/workflows/java-ci.yml`](.github/workflows/java-ci.yml).
