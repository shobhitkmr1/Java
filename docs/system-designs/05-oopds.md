# System Designs — Package 5: Data Structures & OOP (`programs/oopds/`)

[<- Back to Master System Design](../SYSTEM_DESIGN.md) | [<- Back to README](../../README.md)

This module implements **10 stateful data structures and object-oriented domain models**, balancing strict encapsulation, loitering-free memory cleanup, BigDecimal financial precision, and clean interface contracts.

```mermaid
classDiagram
    class ArrayStack~T~ {
        -Object[] data
        -int size
        +push(T) void
        +pop() T
        +peek() T
    }
    class CircularQueue~T~ {
        -Object[] ring
        -int head, tail, size
        +enqueue(T) boolean
        +dequeue() T
    }
    class LRUCache~K,V~ {
        -int capacity
        -LinkedHashMap~K,V~ map
        +get(K) V
        +put(K, V) void
    }
    class BankAccount {
        -String accountNumber
        -BigDecimal balance
        -List~String~ ledger
        +deposit(BigDecimal) void
        +withdraw(BigDecimal) void
        +getLedger() List~String~
    }
    class Shape {
        <<interface>>
        +area() double
        +perimeter() double
    }
    Shape <|.. Circle
    Shape <|.. Rectangle
    Shape <|.. Triangle
```

## Package Index

| # | Class | Core Mechanism | Primary Time Bounds | Space Complexity | Source |
|---|-------|----------------|---------------------|------------------|--------|
| 41 | [`ArrayStack`](#41-arraystack) | Amortized doubling `Object[]` | `O(1)` amortized push/pop | `O(n)` | [`ArrayStack.java`](../../programs/oopds/ArrayStack.java) |
| 42 | [`CircularQueue`](#42-circularqueue) | Fixed modulo ring buffer | `O(1)` enqueue/dequeue | `O(capacity)` | [`CircularQueue.java`](../../programs/oopds/CircularQueue.java) |
| 43 | [`SinglyLinkedList`](#43-singlylinkedlist) | Pointer list + iterative reversal | `O(1)` prepend, `O(n)` append/del/rev | `O(n)` | [`SinglyLinkedList.java`](../../programs/oopds/SinglyLinkedList.java) |
| 44 | [`MinHeap`](#44-minheap) | Array-backed binary min-heap | `O(log n)` insert/extractMin | `O(n)` | [`MinHeap.java`](../../programs/oopds/MinHeap.java) |
| 45 | [`BinarySearchTree`](#45-binarysearchtree) | Linked BST + sorted traversal | `O(h)` (`O(log n)` avg) | `O(n)` | [`BinarySearchTree.java`](../../programs/oopds/BinarySearchTree.java) |
| 46 | [`LRUCache`](#46-lrucache) | Access-ordered `LinkedHashMap` | `O(1)` get/put | `O(capacity)` | [`LRUCache.java`](../../programs/oopds/LRUCache.java) |
| 47 | [`TriePrefixTree`](#47-trieprefixtree) | `HashMap<Character, TrieNode>` trie | `O(L)` word/prefix lookup | `O(total chars)` | [`TriePrefixTree.java`](../../programs/oopds/TriePrefixTree.java) |
| 48 | [`GraphBFSDFS`](#48-graphbfsdfs) | `LinkedHashSet` adjacency map | `O(V + E)` BFS/DFS | `O(V + E)` | [`GraphBFSDFS.java`](../../programs/oopds/GraphBFSDFS.java) |
| 49 | [`BankAccount`](#49-bankaccount) | Encapsulated `BigDecimal` ledger | `O(1)` tx / `O(1)` immutable view | `O(txCount)` | [`BankAccount.java`](../../programs/oopds/BankAccount.java) |
| 50 | [`ShapeHierarchy`](#50-shapehierarchy) | Polymorphic `Shape` contract | `O(1)` per shape / `O(n)` sum | `O(1)` | [`ShapeHierarchy.java`](../../programs/oopds/ShapeHierarchy.java) |

---

### 41. ArrayStack

- **Source**: [`ArrayStack.java`](../../programs/oopds/ArrayStack.java)
- **Architecture & Responsibility**: Generic dynamically resizing LIFO stack avoiding `java.util.Vector` synchronization overhead.
- **API Contract**:
  - `public ArrayStack()`, `public ArrayStack(int initialCapacity)`
  - `public void push(T item)`, `public T pop()`, `public T peek()`, `public int size()`, `public boolean isEmpty()`
- **Algorithm & Design Trade-offs**: Defaults to capacity `8` and doubles array capacity on overflow via `Arrays.copyOf`. `pop()` nulls out `data[size]` immediately to prevent object loitering (GC retention).
- **Complexity**: Amortized `O(1)` `push` (`O(n)` resize), `O(1)` `pop`/`peek`/`size`; `O(n)` space.
- **Invariants & Failure Guards**: Rejects `initialCapacity <= 0` with `IllegalArgumentException`; `pop`/`peek` on empty stack throw `EmptyStackException`.
- **Verification**: Covered in `ProgramSuiteTest.testOopAndDataStructures()`.

### 42. CircularQueue

- **Source**: [`CircularQueue.java`](../../programs/oopds/CircularQueue.java)
- **Architecture & Responsibility**: Fixed-capacity bounded FIFO queue backed by a wrap-around array.
- **API Contract**:
  - `public CircularQueue(int capacity)`
  - `public boolean enqueue(T item)`, `public T dequeue()`, `public T peek()`
  - `public int size()`, `public boolean isEmpty()`, `public boolean isFull()`
- **Algorithm & Design Trade-offs**: Uses explicit `size` alongside `(head + 1) % ring.length` and `(tail + 1) % ring.length` pointers instead of sacrificing one array slot to disambiguate full vs empty. Nulls vacated slots in `dequeue()`.
- **Complexity**: Strict `O(1)` per operation; `O(capacity)` fixed memory.
- **Invariants & Failure Guards**: Non-positive capacity throws `IllegalArgumentException`; full `enqueue` returns `false`; empty `dequeue`/`peek` throws `NoSuchElementException`.
- **Verification**: Covered in `ProgramSuiteTest.testOopAndDataStructures()`.

### 43. SinglyLinkedList

- **Source**: [`SinglyLinkedList.java`](../../programs/oopds/SinglyLinkedList.java)
- **Architecture & Responsibility**: Generic singly linked collection supporting head/tail insertion, first-match value deletion, and in-place reversal.
- **API Contract**:
  - `public void prepend(T value)`, `public void append(T value)`, `public boolean deleteValue(T target)`
  - `public void reverse()`, `public List<T> toList()`, `public int size()`
- **Algorithm & Design Trade-offs**: Encapsulates private `Node<T>` links with a cached `size` field (`O(1)` size queries) and supports null elements cleanly in `deleteValue`. `reverse` relinks pointers in-place iteratively (`O(1)` extra space).
- **Complexity**: `O(1)` `prepend`/`size`; `O(n)` `append`, `deleteValue`, `reverse`, and `toList`; `O(n)` node space.
- **Invariants & Failure Guards**: Safely handles empty list deletion (`false`) and single-node edge cases.
- **Verification**: Covered in `ProgramSuiteTest.testOopAndDataStructures()`.

### 44. MinHeap

- **Source**: [`MinHeap.java`](../../programs/oopds/MinHeap.java)
- **Architecture & Responsibility**: Array-backed binary min-priority queue for `int` elements.
- **API Contract**:
  - `public void insert(int value)`, `public int extractMin()`, `public int peek()`, `public int size()`
- **Algorithm & Design Trade-offs**: Backed by `ArrayList<Integer>` with standard index arithmetic (`parent = (idx - 1) / 2`, `left = 2*idx + 1`, `right = 2*idx + 2`) and `siftUp`/`siftDown` restoring the parent-min invariant.
- **Complexity**: `O(log n)` `insert` and `extractMin`, `O(1)` `peek`/`size`; `O(n)` storage.
- **Invariants & Failure Guards**: `extractMin` and `peek` throw `NoSuchElementException` on an empty heap.
- **Verification**: Covered in `ProgramSuiteTest.testOopAndDataStructures()`.

### 45. BinarySearchTree

- **Source**: [`BinarySearchTree.java`](../../programs/oopds/BinarySearchTree.java)
- **Architecture & Responsibility**: Ordered dictionary supporting insertion, membership check, and sorted in-order extraction.
- **API Contract**:
  - `public void insert(int value)`, `public boolean contains(int value)`, `public List<Integer> inOrder()`
- **Algorithm & Design Trade-offs**: Deduplicates inserted values (`<` left, `>` right), uses iterative lookup in `contains` (`O(1)` space), and produces ascending elements via recursive `left -> root -> right` in-order traversal.
- **Complexity**: `O(h)` per `insert`/`contains` (`O(log n)` balanced, `O(n)` skewed), `O(n)` for `inOrder()`.
- **Invariants & Failure Guards**: Strict BST inequality invariant guarantees duplicate insertions remain idempotent.
- **Verification**: Covered in `ProgramSuiteTest.testOopAndDataStructures()`.

### 46. LRUCache

- **Source**: [`LRUCache.java`](../../programs/oopds/LRUCache.java)
- **Architecture & Responsibility**: Generic Least Recently Used cache combining `O(1)` lookup and eviction without JDK 21-only APIs.
- **API Contract**:
  - `public LRUCache(int capacity)`
  - `public V get(K key)`, `public void put(K key, V value)`, `public int size()`
- **Algorithm & Design Trade-offs**: Subclasses `LinkedHashMap<>(capacity, 0.75f, true)` (access-ordered doubly linked hash table) and overrides `removeEldestEntry(Map.Entry<K, V> eldest)` returning `size() > capacity`. Compatible cleanly with JDK 17.
- **Complexity**: `O(1)` expected time per `get`, `put`, and `size`; `O(capacity)` memory.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `capacity <= 0`; `get` returns `null` on miss and promotes accessed keys to most-recent position.
- **Verification**: Covered in `ProgramSuiteTest.testOopAndDataStructures()`.

### 47. TriePrefixTree

- **Source**: [`TriePrefixTree.java`](../../programs/oopds/TriePrefixTree.java)
- **Architecture & Responsibility**: Character-indexed prefix tree supporting arbitrary UTF-16 `char` keys.
- **API Contract**:
  - `public void insert(String word)`, `public boolean search(String word)`, `public boolean startsWith(String prefix)`
- **Algorithm & Design Trade-offs**: Uses `HashMap<Character, TrieNode>` at each `TrieNode` rather than fixed `TrieNode[26]`, supporting uppercase, digits, symbols, and sparse alphabets efficiently. Shared `walk(String)` helper backs both `search` and `startsWith`.
- **Complexity**: `O(L)` time per insert/search/prefix where `L` is string length; `O(total chars)` node space.
- **Invariants & Failure Guards**: Safely ignores `null`/empty strings on `insert` and returns `false` on `search`/`startsWith`.
- **Verification**: Covered in `ProgramSuiteTest.testOopAndDataStructures()`.

### 48. GraphBFSDFS

- **Source**: [`GraphBFSDFS.java`](../../programs/oopds/GraphBFSDFS.java)
- **Architecture & Responsibility**: Dynamic integer-vertex adjacency-list graph supporting directed and undirected edges plus BFS/DFS traversal.
- **API Contract**:
  - `public void addEdge(int u, int v, boolean bidirectional)`
  - `public List<Integer> bfs(int start)`, `public List<Integer> dfs(int start)`
- **Algorithm & Design Trade-offs**: Uses `LinkedHashSet<Integer>` neighbor buckets for deterministic traversal order and automatic parallel-edge deduplication. Iterative `ArrayDeque` backs BFS while recursive `dfsVisit` visits neighbors depth-first.
- **Complexity**: `O(1)` amortized `addEdge`; `O(V + E)` time and `O(V)` visited/queue space per traversal.
- **Invariants & Failure Guards**: Absent `start` vertices safely return empty traversal lists instead of throwing `NullPointerException`.
- **Verification**: Covered in `ProgramSuiteTest.testOopAndDataStructures()`.

### 49. BankAccount

- **Source**: [`BankAccount.java`](../../programs/oopds/BankAccount.java)
- **Architecture & Responsibility**: Domain aggregate demonstrating financial precision and state encapsulation.
- **API Contract**:
  - `public BankAccount(String accountNumber, BigDecimal initialDeposit)`
  - `public void deposit(BigDecimal amount)`, `public void withdraw(BigDecimal amount)`
  - `public String getAccountNumber()`, `public BigDecimal getBalance()`, `public List<String> getLedger()`
- **Algorithm & Design Trade-offs**: Uses `BigDecimal` instead of binary floating-point `double` to prevent rounding drift, appends immutable audit entries (`OPEN:`, `DEPOSIT:`, `WITHDRAW:`), and exposes `Collections.unmodifiableList(ledger)` so external callers cannot tamper with history.
- **Complexity**: `O(1)` per transaction/query; `O(transactions)` ledger memory.
- **Invariants & Failure Guards**: Null/blank `accountNumber`, negative `initialDeposit`, or non-positive deposit/withdrawal amounts throw `IllegalArgumentException`; overdraft attempts throw `IllegalStateException`.
- **Verification**: Covered in `ProgramSuiteTest.testOopAndDataStructures()`.

### 50. ShapeHierarchy

- **Source**: [`ShapeHierarchy.java`](../../programs/oopds/ShapeHierarchy.java)
- **Architecture & Responsibility**: Polymorphic geometry domain model decoupling client aggregation (`totalArea`) from concrete `Shape` implementations.
- **API Contract**:
  - `public interface Shape { double area(); double perimeter(); }`
  - `Circle(double radius)`, `Rectangle(double width, double height)`, `Triangle(double a, double b, double c)`
  - `public static double totalArea(List<Shape> shapes)`
- **Algorithm & Design Trade-offs**: Computes `Triangle.area()` using Heron's formula `Math.sqrt(s*(s-a)*(s-b)*(s-c))` directly from edge lengths, and aggregates lists via Streams (`shapes.stream().mapToDouble(Shape::area).sum()`).
- **Complexity**: `O(1)` area/perimeter per shape; `O(n)` for `totalArea(shapes)`.
- **Invariants & Failure Guards**: Constructors validate positive radii/dimensions and enforce strict triangle inequalities (`a + b <= c`, `a + c <= b`, `b + c <= a`), throwing `IllegalArgumentException`.
- **Verification**: Covered in `ProgramSuiteTest.testOopAndDataStructures()`.
