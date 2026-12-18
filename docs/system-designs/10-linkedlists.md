# System Designs — Package 10: Linked Lists (`programs/linkedlists/`)

[<- Back to Master System Design](../SYSTEM_DESIGN.md) | [<- Back to README](../../README.md)

This module implements **10 pointer-manipulation linked list systems** emphasizing dummy sentinel nodes, two-pointer tortoise/hare algorithms (`O(1)` auxiliary space), safe list restoration (`PalindromeLinkedList`), `O(n log n)` list merge sorting, and bidirectional `DoublyLinkedList`.

```mermaid
flowchart LR
    LL["linkedlists Package"] --> TwoPtr["Floyd Slow/Fast & Gap Pointers: 91. LinkedListCycle / 92. LinkedListMiddle / 94. RemoveNthFromEnd / 98. IntersectionNode"]
    LL --> InPlaceRev["In-Place Rewiring: 95. PalindromeLinkedList / 97. ReverseKGroup"]
    LL --> MergeSort["Divide, Merge & Arithmetic: 93. MergeSortedLists / 99. SortLinkedList / 100. AddTwoNumbersList"]
    LL --> BiDir["Doubly Linked Structure: 96. DoublyLinkedList"]
```

## Package Index

| # | Class | Core Technique | Time Complexity | Space Complexity | Source |
|---|-------|----------------|-----------------|------------------|--------|
| 91 | [`LinkedListCycle`](#91-linkedlistcycle) | Floyd slow/fast pointers | `O(n)` | `O(1)` | [`LinkedListCycle.java`](../../programs/linkedlists/LinkedListCycle.java) |
| 92 | [`LinkedListMiddle`](#92-linkedlistmiddle) | Fast/slow mid locator | `O(n)` | `O(1)` | [`LinkedListMiddle.java`](../../programs/linkedlists/LinkedListMiddle.java) |
| 93 | [`MergeSortedLists`](#93-mergesortedlists) | Sentinel-tail merge relinking | `O(n + m)` | `O(1)` | [`MergeSortedLists.java`](../../programs/linkedlists/MergeSortedLists.java) |
| 94 | [`RemoveNthFromEnd`](#94-removenthfromend) | Fixed-gap single pass + dummy | `O(n)` | `O(1)` | [`RemoveNthFromEnd.java`](../../programs/linkedlists/RemoveNthFromEnd.java) |
| 95 | [`PalindromeLinkedList`](#95-palindromelinkedlist) | Half reverse + compare + restore | `O(n)` | `O(1)` | [`PalindromeLinkedList.java`](../../programs/linkedlists/PalindromeLinkedList.java) |
| 96 | [`DoublyLinkedList`](#96-doublylinkedlist) | Generic `head`/`tail` double links | `O(1)` ends / `O(n)` del | `O(n)` | [`DoublyLinkedList.java`](../../programs/linkedlists/DoublyLinkedList.java) |
| 97 | [`ReverseKGroup`](#97-reversekgroup) | Segment probe + in-place reverse | `O(n)` | `O(1)` | [`ReverseKGroup.java`](../../programs/linkedlists/ReverseKGroup.java) |
| 98 | [`IntersectionNode`](#98-intersectionnode) | Cross-head path equalization | `O(n + m)` | `O(1)` | [`IntersectionNode.java`](../../programs/linkedlists/IntersectionNode.java) |
| 99 | [`SortLinkedList`](#99-sortlinkedlist) | Top-down list merge sort | `O(n log n)` | `O(log n)` stack | [`SortLinkedList.java`](../../programs/linkedlists/SortLinkedList.java) |
| 100 | [`AddTwoNumbersList`](#100-addtwonumberslist) | Ripple-carry node stream | `O(max(n, m))` | `O(max(n, m))` | [`AddTwoNumbersList.java`](../../programs/linkedlists/AddTwoNumbersList.java) |

---

### 91. LinkedListCycle

- **Source**: [`LinkedListCycle.java`](../../programs/linkedlists/LinkedListCycle.java)
- **Architecture & Responsibility**: Determines whether a singly linked list contains a reference cycle without allocating a `HashSet`.
- **API Contract**:
  - `public static class ListNode { public final int val; public ListNode next; ... }`
  - `public static boolean hasCycle(ListNode head)`
- **Algorithm & Design Trade-offs**: Advances `slow` by 1 step and `fast` by 2 steps; reference equality (`slow == fast`) proves cycle presence while using `O(1)` memory versus `O(n)` visited tracking.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: `null` or 1-node acyclic lists cleanly terminate returning `false`.
- **Verification**: Covered in `Batch1Test.testLinkedLists()` (both acyclic and cyclic cases).

### 92. LinkedListMiddle

- **Source**: [`LinkedListMiddle.java`](../../programs/linkedlists/LinkedListMiddle.java)
- **Architecture & Responsibility**: Returns the middle node of a singly linked list in one traversal (returning the second middle on even lengths).
- **API Contract**:
  - `public static ListNode findMiddle(ListNode head)`
- **Algorithm & Design Trade-offs**: Advances `slow` once per two `fast` hops instead of counting list length in two separate passes.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Safely returns `null` when `head == null`.
- **Verification**: Covered in `Batch1Test.testLinkedLists()`.

### 93. MergeSortedLists

- **Source**: [`MergeSortedLists.java`](../../programs/linkedlists/MergeSortedLists.java)
- **Architecture & Responsibility**: Splices two ascending sorted linked lists into one sorted list in-place.
- **API Contract**:
  - `public static ListNode merge(ListNode a, ListNode b)`
  - `public static List<Integer> toList(ListNode head)`
- **Algorithm & Design Trade-offs**: Uses a dummy sentinel `ListNode(0)` to avoid special-casing head initialization and attaches the non-exhausted remainder directly in `O(1)` (`tail.next = (a != null) ? a : b`).
- **Complexity**: `O(n + m)` time, `O(1)` auxiliary space.
- **Invariants & Failure Guards**: Null input lists return the other list cleanly (or `null` if both null).
- **Verification**: Covered in `Batch1Test.testLinkedLists()`.

### 94. RemoveNthFromEnd

- **Source**: [`RemoveNthFromEnd.java`](../../programs/linkedlists/RemoveNthFromEnd.java)
- **Architecture & Responsibility**: Deletes the `n`-th node from the tail of a singly linked list in a single pass.
- **API Contract**:
  - `public static ListNode removeNth(ListNode head, int n)`
  - `public static List<Integer> toList(ListNode head)`
- **Algorithm & Design Trade-offs**: Prepending a dummy node `dummy.next = head` unifies deleting the head node with deleting interior nodes; advancing `lead` by `n + 1` steps sets the exact pointer gap before moving `lead` and `lag` together.
- **Complexity**: `O(n)` single pass, `O(1)` space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `n <= 0` or if `n` exceeds the list length (`lead == null` during lead-out).
- **Verification**: Covered in `Batch1Test.testLinkedLists()` (`[1, 2, 3]`, `n=2` -> `[1, 3]`).

### 95. PalindromeLinkedList

- **Source**: [`PalindromeLinkedList.java`](../../programs/linkedlists/PalindromeLinkedList.java)
- **Architecture & Responsibility**: Checks palindrome symmetry across node values in `O(1)` space **without leaving the caller's list structurally mutated**.
- **API Contract**:
  - `public static boolean isPalindrome(ListNode head)`
- **Algorithm & Design Trade-offs**: Locates the end of the first half (`fast.next != null && fast.next.next != null`), reverses `slow.next`, compares left and right halves, and explicitly restores the original link structure via `slow.next = reverse(secondHalf)` before returning.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: `null` and 1-node lists return `true`; post-condition preserves original list topology.
- **Verification**: Covered in `Batch1Test.testLinkedLists()` (`1->2->1`).

### 96. DoublyLinkedList

- **Source**: [`DoublyLinkedList.java`](../../programs/linkedlists/DoublyLinkedList.java)
- **Architecture & Responsibility**: Generic bidirectional list maintaining both `head` and `tail` pointers with cached `size`.
- **API Contract**:
  - `public void addFirst(T val)`, `public void addLast(T val)`, `public boolean remove(T target)`
  - `public List<T> toList()`, `public List<T> toReverseList()`, `public int size()`
- **Algorithm & Design Trade-offs**: Bidirectional `Node<T>` links enable `O(1)` insertions at both ends and forward/reverse iteration; `remove` relinks predecessor/successor cleanly including null values.
- **Complexity**: `O(1)` `addFirst`, `addLast`, `size`; `O(n)` `remove`, `toList`, `toReverseList`.
- **Invariants & Failure Guards**: Safely updates `head` and `tail` on empty/single-element insertion and deletion; `remove` supports `null` targets safely.
- **Verification**: Covered in `Batch1Test.testLinkedLists()`.

### 97. ReverseKGroup

- **Source**: [`ReverseKGroup.java`](../../programs/linkedlists/ReverseKGroup.java)
- **Architecture & Responsibility**: Reverses linked list nodes in chunks of `k`, leaving trailing chunks shorter than `k` untouched.
- **API Contract**:
  - `public static ListNode reverseKGroup(ListNode head, int k)`
  - `public static List<Integer> toList(ListNode head)`
- **Algorithm & Design Trade-offs**: Probes `k` nodes ahead via `kth` before rewiring each block iteratively (`prev = groupNext`) so partial trailing segments remain unchanged, achieving `O(1)` extra space compared to recursive k-group reversal.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: `k <= 1` or `head == null` short-circuits immediately returning `head`.
- **Verification**: Covered in `Batch1Test.testLinkedLists()` (`[1,2,3,4], k=2` -> `[2,1,4,3]`).

### 98. IntersectionNode

- **Source**: [`IntersectionNode.java`](../../programs/linkedlists/IntersectionNode.java)
- **Architecture & Responsibility**: Locates the first shared `ListNode` reference where two singly linked lists converge.
- **API Contract**:
  - `public static ListNode getIntersection(ListNode headA, ListNode headB)`
- **Algorithm & Design Trade-offs**: Dual pointers swap heads upon reaching `null` (`pA = headB`, `pB = headA`), equalizing path length `lenA + lenB` so both pointers reach the shared node (or `null` simultaneously) in at most two passes without computing explicit list lengths.
- **Complexity**: `O(n + m)` time, `O(1)` space.
- **Invariants & Failure Guards**: Disjoint lists cleanly terminate when `pA == pB == null`; checks reference equality (`!=`), not node integer value.
- **Verification**: Covered in `Batch1Test.testLinkedLists()`.

### 99. SortLinkedList

- **Source**: [`SortLinkedList.java`](../../programs/linkedlists/SortLinkedList.java)
- **Architecture & Responsibility**: Deterministic `O(n log n)` merge sort tailored to singly linked lists without random array indexing.
- **API Contract**:
  - `public static ListNode sort(ListNode head)`
  - `public static List<Integer> toList(ListNode head)`
- **Algorithm & Design Trade-offs**: Initializes `fast = head.next` (not `head`) when finding the midpoint so 2-node lists split into two 1-node halves rather than recursing infinitely on `[2, 0]`, splits with `slow.next = null`, and merges halves iteratively with a sentinel dummy node.
- **Complexity**: `O(n log n)` guaranteed time, `O(log n)` recursion stack space.
- **Invariants & Failure Guards**: Null or single-node lists return immediately.
- **Verification**: Covered in `Batch1Test.testLinkedLists()` (`[4, 1, 3]` -> `[1, 3, 4]`).

### 100. AddTwoNumbersList

- **Source**: [`AddTwoNumbersList.java`](../../programs/linkedlists/AddTwoNumbersList.java)
- **Architecture & Responsibility**: Arbitrary-length unsigned integer addition across reverse-ordered digit linked lists.
- **API Contract**:
  - `public static ListNode add(ListNode l1, ListNode l2)`
  - `public static List<Integer> toList(ListNode head)`
- **Algorithm & Design Trade-offs**: Streams nodes iteratively with carry (`while (l1 != null || l2 != null || carry != 0)`), avoiding overflow limits of converting lists into `int`/`long` primitives and emitting final carry nodes seamlessly.
- **Complexity**: `O(max(n, m))` time and output list space.
- **Invariants & Failure Guards**: Cleanly handles lists of different lengths, null lists (`0`), and final overflow carry (`24 + 56 -> [7, 0, 1]`).
- **Verification**: Covered in `Batch1Test.testLinkedLists()`.
