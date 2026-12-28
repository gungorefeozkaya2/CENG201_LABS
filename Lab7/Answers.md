# Lab 7 Answers

Güngör Efe Özkaya - 220444012

## Exercise 1: Reverse a Queue

**1. What would happen if we placed queue2.enqueue(value) before the recursive call?**

The values would be added in the same order they were removed, so queue2 would be 10 -> 20 -> 30 -> 40 -> 50. It would only copy the queue, not reverse it.

**2. What is the time complexity?**

O(n). Every element is dequeued once and enqueued once.

## Exercise 2: Part D

| Structure | Operation | Best case | Worst case |
|---|---|---|---|
| Queue | Enqueue (with rear) | O(1) | O(1) |
| Queue | Dequeue | O(1) | O(1) |
| Doubly Linked List | Insert at end (with tail) | O(1) | O(1) |
| Doubly Linked List | Search by ID | O(1) | O(n) |
| Doubly Linked List | Delete by ID | O(1) | O(n) |
| Selection Sort | sorting | O(n^2) | O(n^2) |
| Insertion Sort | sorting | O(n) | O(n^2) |

**Why do the sorting algorithms have different complexities?**

Selection Sort: O(n^2) in all cases. It always looks at the rest of the list to find the minimum, even if the list is already sorted.

Insertion Sort: Best case O(n). If the list is already sorted, every student is compared only once and nothing moves. If it is in reverse order it is O(n^2).
