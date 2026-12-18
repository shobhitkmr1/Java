# System Designs — Package 9: Trees & Graphs (`programs/treesgraphs/`)

[<- Back to Master System Design](../SYSTEM_DESIGN.md) | [<- Back to README](../../README.md)

This module spans **10 binary tree and graph algorithms**, using standalone static nested `TreeNode` types per tree file and compact adjacency lists / Union-Find structures / `PriorityQueue` min-heaps for weighted, directed, and undirected graphs.

```mermaid
flowchart LR
    TG["treesgraphs Package"] --> BT["Binary Trees: 81. BinaryTreeHeight / 82. TreeLevelOrder / 83. LowestCommonAncestor / 84. InvertBinaryTree / 85. ValidateBST"]
    TG --> DAG["Directed Graphs: 86. TopologicalSort (Kahn BFS) / 87. CycleDetectorDirected (3-color DFS)"]
    TG --> UG["Undirected & Weighted: 88. ConnectedComponents (BFS) / 89. DijkstraShortestPath (Min-Heap) / 90. DisjointSetUnion (Rank + Path Comp)"]
```

## Package Index

| # | Class | Core Technique | Time Complexity | Space Complexity | Source |
|---|-------|----------------|-----------------|------------------|--------|
| 81 | [`BinaryTreeHeight`](#81-binarytreeheight) | Recursive post-order DFS | `O(n)` | `O(h)` stack | [`BinaryTreeHeight.java`](../../programs/treesgraphs/BinaryTreeHeight.java) |
| 82 | [`TreeLevelOrder`](#82-treelevelorder) | Depth-batched `ArrayDeque` BFS | `O(n)` | `O(w)` queue + output | [`TreeLevelOrder.java`](../../programs/treesgraphs/TreeLevelOrder.java) |
| 83 | [`LowestCommonAncestor`](#83-lowestcommonancestor) | Bottom-up `p`/`q` split DFS | `O(n)` | `O(h)` stack | [`LowestCommonAncestor.java`](../../programs/treesgraphs/LowestCommonAncestor.java) |
| 84 | [`InvertBinaryTree`](#84-invertbinarytree) | Recursive post-order mirror swap | `O(n)` | `O(h)` stack | [`InvertBinaryTree.java`](../../programs/treesgraphs/InvertBinaryTree.java) |
| 85 | [`ValidateBST`](#85-validatebst) | Exclusive `long` interval bounds | `O(n)` | `O(h)` stack | [`ValidateBST.java`](../../programs/treesgraphs/ValidateBST.java) |
| 86 | [`TopologicalSort`](#86-topologicalsort) | Kahn's in-degree BFS + cycle error | `O(V + E)` | `O(V + E)` | [`TopologicalSort.java`](../../programs/treesgraphs/TopologicalSort.java) |
| 87 | [`CycleDetectorDirected`](#87-cycledetectordirected) | 3-state coloring DFS (`0/1/2`) | `O(V + E)` | `O(V + E)` | [`CycleDetectorDirected.java`](../../programs/treesgraphs/CycleDetectorDirected.java) |
| 88 | [`ConnectedComponents`](#88-connectedcomponents) | Unweighted BFS flood labeling | `O(V + E)` | `O(V + E)` | [`ConnectedComponents.java`](../../programs/treesgraphs/ConnectedComponents.java) |
| 89 | [`DijkstraShortestPath`](#89-dijkstrashortestpath) | Lazy-deletion `PriorityQueue` | `O((V + E) log V)` | `O(V + E)` | [`DijkstraShortestPath.java`](../../programs/treesgraphs/DijkstraShortestPath.java) |
| 90 | [`DisjointSetUnion`](#90-disjointsetunion) | Path compression + union by rank | `O(alpha(n))` amortized | `O(n)` | [`DisjointSetUnion.java`](../../programs/treesgraphs/DisjointSetUnion.java) |

---

### 81. BinaryTreeHeight

- **Source**: [`BinaryTreeHeight.java`](../../programs/treesgraphs/BinaryTreeHeight.java)
- **Architecture & Responsibility**: Defines self-contained `TreeNode` (`val`, `left`, `right`) and computes maximum node height and cardinality.
- **API Contract**:
  - `public static class TreeNode { public final int val; public TreeNode left, right; ... }`
  - `public static int maxDepth(TreeNode root)`, `public static int countNodes(TreeNode root)`
- **Algorithm & Design Trade-offs**: Evaluates subtrees bottom-up (`1 + max(...)` and `1 + left + right`), keeping code minimal with self-contained node definitions so the file compiles standalone.
- **Complexity**: `O(n)` time, `O(h)` recursion stack space.
- **Invariants & Failure Guards**: `null` tree cleanly yields `0` for both depth and node count.
- **Verification**: Covered in `Batch1Test.testTreesGraphs()`.

### 82. TreeLevelOrder

- **Source**: [`TreeLevelOrder.java`](../../programs/treesgraphs/TreeLevelOrder.java)
- **Architecture & Responsibility**: Serializes a binary tree into depth-grouped level lists via Breadth-First Search.
- **API Contract**:
  - `public static List<List<Integer>> traverse(TreeNode root)`
- **Algorithm & Design Trade-offs**: Snapshots `int levelSize = queue.size()` at the start of each level iteration using `ArrayDeque<TreeNode>` so level boundaries stay exact without sentinel `null` tokens.
- **Complexity**: `O(n)` time, `O(w + n)` space (`w` = max level width).
- **Invariants & Failure Guards**: Null `root` returns an empty `List`.
- **Verification**: Covered in `Batch1Test.testTreesGraphs()`.

### 83. LowestCommonAncestor

- **Source**: [`LowestCommonAncestor.java`](../../programs/treesgraphs/LowestCommonAncestor.java)
- **Architecture & Responsibility**: Locates the deepest shared ancestor node of target references `p` and `q` in a general binary tree (not necessarily a BST).
- **API Contract**:
  - `public static TreeNode findLCA(TreeNode root, TreeNode p, TreeNode q)`
- **Algorithm & Design Trade-offs**: Uses reference identity (`root == p || root == q`) rather than node values so duplicate node values cannot misroute ancestors. Returns `root` whenever `left != null && right != null`.
- **Complexity**: `O(n)` time, `O(h)` call stack space (versus `O(n)` parent-pointer maps).
- **Invariants & Failure Guards**: Safely returns `null` when `root == null` or neither node exists.
- **Verification**: Covered in `Batch1Test.testTreesGraphs()`.

### 84. InvertBinaryTree

- **Source**: [`InvertBinaryTree.java`](../../programs/treesgraphs/InvertBinaryTree.java)
- **Architecture & Responsibility**: Reflects every node's left and right child references in-place.
- **API Contract**:
  - `public static TreeNode invert(TreeNode root)`
- **Algorithm & Design Trade-offs**: Temporarily holds `root.left`, recurses on inverted subtrees simultaneously, and reassigns swapped references (`O(1)` extra heap).
- **Complexity**: `O(n)` time, `O(h)` stack space.
- **Invariants & Failure Guards**: Null subtrees return `null` cleanly.
- **Verification**: Covered in `Batch1Test.testTreesGraphs()`.

### 85. ValidateBST

- **Source**: [`ValidateBST.java`](../../programs/treesgraphs/ValidateBST.java)
- **Architecture & Responsibility**: Verifies the strict Binary Search Tree ordering invariant across whole subtrees (not just immediate children).
- **API Contract**:
  - `public static boolean isValidBST(TreeNode root)`
- **Algorithm & Design Trade-offs**: Propagates open intervals `(minExclusive, maxExclusive)` typed as `long` (`Long.MIN_VALUE` to `Long.MAX_VALUE`), avoiding subtle edge failures when valid BST nodes carry `Integer.MIN_VALUE` or `Integer.MAX_VALUE`. Enforces strict inequalities (`node.val <= minExclusive || node.val >= maxExclusive`).
- **Complexity**: `O(n)` time, `O(h)` stack space.
- **Invariants & Failure Guards**: Empty tree (`null`) returns `true`; traps deep subtree violations (`bst.right.left = 4` under `5`).
- **Verification**: Covered in `Batch1Test.testTreesGraphs()` (both valid and invalid BST cases).

### 86. TopologicalSort

- **Source**: [`TopologicalSort.java`](../../programs/treesgraphs/TopologicalSort.java)
- **Architecture & Responsibility**: Produces a valid linear dependency ordering for Directed Acyclic Graphs (DAGs).
- **API Contract**:
  - `public static List<Integer> sort(int numVertices, int[][] edges)`
- **Algorithm & Design Trade-offs**: Implements Kahn's BFS (`inDegree[]` + `ArrayDeque` initialized with 0-in-degree vertices). Comparing `order.size() != numVertices` provides exact cycle detection with zero recursion overhead.
- **Complexity**: `O(V + E)` time, `O(V + E)` adjacency/queue space.
- **Invariants & Failure Guards**: Negative `numVertices` throws `IllegalArgumentException`; cyclic directed graphs throw `IllegalStateException`.
- **Verification**: Covered in `Batch1Test.testTreesGraphs()` (DAG ordering + cycle exception).

### 87. CycleDetectorDirected

- **Source**: [`CycleDetectorDirected.java`](../../programs/treesgraphs/CycleDetectorDirected.java)
- **Architecture & Responsibility**: Non-destructive predicate determining whether a directed graph contains any cycle.
- **API Contract**:
  - `public static boolean hasCycle(int numVertices, int[][] edges)`
- **Algorithm & Design Trade-offs**: Maintains a 3-state color array (`0=unvisited`, `1=visiting`, `2=visited`) during DFS. Hitting a vertex in state `1` signals a back-edge within the active recursion path (cycle), whereas hitting state `2` skips already-verified acyclic subgraphs in `O(1)`.
- **Complexity**: `O(V + E)` time, `O(V + E)` graph + state + stack space.
- **Invariants & Failure Guards**: Checks all components `0..numVertices-1` so disconnected subgraphs with cycles are still detected.
- **Verification**: Covered in `Batch1Test.testTreesGraphs()` (cyclic and acyclic cases).

### 88. ConnectedComponents

- **Source**: [`ConnectedComponents.java`](../../programs/treesgraphs/ConnectedComponents.java)
- **Architecture & Responsibility**: Counts maximal connected subgraphs in an undirected vertex set `0..numVertices-1`.
- **API Contract**:
  - `public static int countComponents(int numVertices, int[][] edges)`
- **Algorithm & Design Trade-offs**: Builds symmetric adjacency lists (`u <-> v`) and runs iterative BFS via `ArrayDeque` from each unvisited root, preventing recursion overflow on deep line graphs (`V` up to tens of thousands).
- **Complexity**: `O(V + E)` time, `O(V + E)` space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` for negative `numVertices`.
- **Verification**: Covered in `Batch1Test.testTreesGraphs()` (`5` vertices, `3` edges -> `2` components).

### 89. DijkstraShortestPath

- **Source**: [`DijkstraShortestPath.java`](../../programs/treesgraphs/DijkstraShortestPath.java)
- **Architecture & Responsibility**: Computes shortest distances from `source` to all reachable vertices in a non-negative weighted directed graph.
- **API Contract**:
  - `public static int[] shortestPaths(int numVertices, int[][] weightedEdges, int source)`
- **Algorithm & Design Trade-offs**: Uses typed private Java `record Edge(int to, int weight)` and `record NodeDist(int node, int dist)` ordered in a min-`PriorityQueue`. Employs lazy deletion (`if (cur.dist > dist[cur.node]) continue;`) instead of `O(V)` priority-queue decrease-key lookups.
- **Complexity**: `O((V + E) log V)` time, `O(V + E)` graph and heap space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` when `source` is out of `[0, numVertices)` or any edge has negative weight `e[2] < 0`. Unreachable vertices retain `Integer.MAX_VALUE`.
- **Verification**: Covered in `Batch1Test.testTreesGraphs()` (`{0, 3, 1, 4}`).

### 90. DisjointSetUnion

- **Source**: [`DisjointSetUnion.java`](../../programs/treesgraphs/DisjointSetUnion.java)
- **Architecture & Responsibility**: Dynamic connectivity data structure tracking equivalence classes and live component count.
- **API Contract**:
  - `public DisjointSetUnion(int n)`
  - `public int find(int x)`, `public boolean union(int a, int b)`
  - `public boolean connected(int a, int b)`, `public int getComponentCount()`
- **Algorithm & Design Trade-offs**: Pairs recursive path compression (`parent[x] = find(parent[x])`) with union by tree rank (`rank[]`) and decrements `componentCount` strictly when merging distinct roots (`union` returns `boolean` indicating whether a merge occurred).
- **Complexity**: `O(alpha(n))` amortized inverse-Ackermann time per `find`/`union`/`connected`; `O(n)` array space.
- **Invariants & Failure Guards**: Constructor throws `IllegalArgumentException` when `n <= 0`.
- **Verification**: Covered in `Batch1Test.testTreesGraphs()`.
