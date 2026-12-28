# Lab 6 Answers

Güngör Efe Özkaya - 220444012

## Exercise 1: Browser History

**1. Current page after each operation**

| Operation | Current page |
|---|---|
| Initial state | null |
| Visit Google | google.com |
| Visit YouTube | youtube.com |
| Go back | google.com |
| Visit Facebook | Facebook.com |
| Go back | google.com |
| Go forward | Facebook.com |
| Visit StackOverflow | stackoverflow.com |

**2. What happens to the forward stack when a new page is visited?**

It is cleared. After visiting a new page the old forward pages are not valid anymore.

**3. Why are stacks appropriate for this problem?**

The last page we visited is the first one we go back to, which is LIFO.

**4. Time complexity**

| Method | Complexity | Explanation |
|---|---|---|
| push() | O(1) | only top changes |
| pop() | O(1) | only top changes |
| peek() | O(1) | just reads top |
| visit() | O(n) worst case | the forward stack is cleared one by one |
| goBack() | O(1) | one push and one pop |
| goForward() | O(1) | one push and one pop |

## Exercise 2: Reverse Array

Time complexity is O(n). There are about n/2 recursive calls and each one does a single swap.

## Homework

**A. Operation complexity**

| Operation | Singly | Doubly | Stack | Queue |
|---|---|---|---|---|
| Insert at beginning | O(1) | O(1) | O(1) (push) | not a queue operation |
| Insert at end | O(n) | O(1) | not a stack operation | O(1) (enqueue) |
| Delete from beginning | O(1) | O(1) | O(1) (pop) | O(1) (dequeue) |
| Delete from end | O(n) | O(1) | not a stack operation | not a queue operation |
| Access the middle | O(n) | O(n) | O(n) | O(n) |
| Search | O(n) | O(n) | O(n) | O(n) |
| Peek first/top | O(1) | O(1) | O(1) | O(1) |

Singly linked list only has head, so inserting at the end needs a traversal.

**B. Scenarios**

1. Stack (or a singly linked list). Inserting and deleting at the beginning are both O(1).
2. Doubly linked list. We can go back with prev, in a singly linked list we can't. Deleting the last element is O(1) in a doubly linked list with tail and O(n) in a singly linked list, because we have to find the node before the last one.
3. Queue, because it is FIFO. Insertion and deletion are O(1). With a stack the last document would be printed first, so the first one would wait.

**C. Sequence (no tail pointer)**

a.

| Operation | Complexity |
|---|---|
| Insert 5 at the beginning | O(1) |
| Insert 60 at the end | O(n) |
| Delete 30 | O(n) |
| Search for 40 | O(n) |
| Delete the last node | O(n) |
| Access the middle | O(n) |

b. All of them except inserting at the beginning.

c. It would be O(1), because tail.prev gives the node before the last one.

d. The O(n) ones (2, 3, 4, 5 and 6). Inserting at the beginning stays the same.
