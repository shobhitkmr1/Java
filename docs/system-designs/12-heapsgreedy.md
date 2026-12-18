# System Designs — Package 12: Heaps & Greedy (`programs/heapsgreedy/`)

[<- Back to Master System Design](../SYSTEM_DESIGN.md) | [<- Back to README](../../README.md)

This module implements **10 priority-queue and greedy optimization algorithms**, pairing bounded `PriorityQueue` heaps (dual-heap streaming median, `k`-way merge, top-`k` selection) with linear-time greedy passes, bucket sorting, and two-pass distribution.

```mermaid
flowchart TB
    HG["heapsgreedy Package"] --> Heaps["Priority Queues: 111. KthLargestElement (size-k minHeap) / 113. MedianStream (lowerMax + upperMin) / 119. MergeKSortedArrays (k-way Record heap)"]
    HG --> Greedy["Linear Greedy Scans: 114. TaskScheduler / 115. JumpGameSolver / 116. GasStationCircuit / 120. CandyDistribution"]
    HG --> SortGreedy["Sorted Greedy & Bucket: 112. TopKFrequentElements / 117. ActivitySelection / 118. FractionalKnapsack"]
```

## Package Index

| # | Class | Core Technique | Time Complexity | Space Complexity | Source |
|---|-------|----------------|-----------------|------------------|--------|
| 111 | [`KthLargestElement`](#111-kthlargestelement) | Size-`k` min-heap | `O(n log k)` | `O(k)` | [`KthLargestElement.java`](../../programs/heapsgreedy/KthLargestElement.java) |
| 112 | [`TopKFrequentElements`](#112-topkfrequentelements) | Frequency map + bucket list | `O(n)` | `O(n)` | [`TopKFrequentElements.java`](../../programs/heapsgreedy/TopKFrequentElements.java) |
| 113 | [`MedianStream`](#113-medianstream) | Balanced max-heap + min-heap | `O(log n)` insert / `O(1)` read | `O(n)` | [`MedianStream.java`](../../programs/heapsgreedy/MedianStream.java) |
| 114 | [`TaskScheduler`](#114-taskscheduler) | Frequency frame formula | `O(n)` | `O(1)` (`int[26]`) | [`TaskScheduler.java`](../../programs/heapsgreedy/TaskScheduler.java) |
| 115 | [`JumpGameSolver`](#115-jumpgamesolver) | Greedy reach & BFS layer jump | `O(n)` | `O(1)` | [`JumpGameSolver.java`](../../programs/heapsgreedy/JumpGameSolver.java) |
| 116 | [`GasStationCircuit`](#116-gasstationcircuit) | Deficit reset + total check | `O(n)` | `O(1)` | [`GasStationCircuit.java`](../../programs/heapsgreedy/GasStationCircuit.java) |
| 117 | [`ActivitySelection`](#117-activityselection) | Sort by finish + `Activity` record | `O(n log n)` | `O(n)` | [`ActivitySelection.java`](../../programs/heapsgreedy/ActivitySelection.java) |
| 118 | [`FractionalKnapsack`](#118-fractionalknapsack) | Value/weight sort + fraction | `O(n log n)` | `O(n)` | [`FractionalKnapsack.java`](../../programs/heapsgreedy/FractionalKnapsack.java) |
| 119 | [`MergeKSortedArrays`](#119-mergeksortedarrays) | K-way `Entry` record min-heap | `O(N log k)` | `O(k + N)` | [`MergeKSortedArrays.java`](../../programs/heapsgreedy/MergeKSortedArrays.java) |
| 120 | [`CandyDistribution`](#120-candydistribution) | Two-pass L->R / R->L scan | `O(n)` | `O(n)` | [`CandyDistribution.java`](../../programs/heapsgreedy/CandyDistribution.java) |

---

### 111. KthLargestElement

- **Source**: [`KthLargestElement.java`](../../programs/heapsgreedy/KthLargestElement.java)
- **Architecture & Responsibility**: Finds the `k`-th largest integer without fully sorting `nums`.
- **API Contract**:
  - `public static int findKthLargest(int[] nums, int k)`
- **Algorithm & Design Trade-offs**: Maintains a min-heap capped at `k` elements (`if (minHeap.size() > k) minHeap.poll()`), evicting smaller values in `O(n log k)` while capping auxiliary space at `O(k)` for streaming compatibility.
- **Complexity**: `O(n log k)` time, `O(k)` heap space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `nums == null || k <= 0 || k > nums.length`.
- **Verification**: Covered in `Batch2Test.testHeapsGreedy()`.

### 112. TopKFrequentElements

- **Source**: [`TopKFrequentElements.java`](../../programs/heapsgreedy/TopKFrequentElements.java)
- **Architecture & Responsibility**: Extracts the `k` most frequent integers in `O(n)` expected time via frequency bucket indexing.
- **API Contract**:
  - `public static int[] topKFrequent(int[] nums, int k)`
- **Algorithm & Design Trade-offs**: Counts occurrences with `HashMap`, stores elements in `List<List<Integer>> buckets` indexed by frequency `0..nums.length` (clean generic type avoiding raw `List[]` array warnings under `-Xlint:all`), and scans buckets descending. Faster than `O(n log k)` heap when `k` is large.
- **Complexity**: `O(n)` time, `O(n)` bucket/map space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` when `nums == null || k < 0`; output size safely caps at `Math.min(k, counts.size())`.
- **Verification**: Covered in `Batch2Test.testHeapsGreedy()`.

### 113. MedianStream

- **Source**: [`MedianStream.java`](../../programs/heapsgreedy/MedianStream.java)
- **Architecture & Responsibility**: Stateful streaming quantile tracker maintaining exact median across dynamic insertions.
- **API Contract**:
  - `public void addNum(int num)`
  - `public double findMedian()`
- **Algorithm & Design Trade-offs**: Maintains `lowerMax` (max-heap holding `ceil(n/2)` lower elements) and `upperMin` (min-heap holding `floor(n/2)` upper elements). Passing every `num` through `lowerMax -> upperMin` and rebalancing preserves ordering and size invariant `0 <= lowerMax.size() - upperMin.size() <= 1`.
- **Complexity**: `O(log n)` `addNum`, `O(1)` `findMedian`, `O(n)` heap storage.
- **Invariants & Failure Guards**: `findMedian` throws `IllegalStateException` when called on an empty stream.
- **Verification**: Covered in `Batch2Test.testHeapsGreedy()`.

### 114. TaskScheduler

- **Source**: [`TaskScheduler.java`](../../programs/heapsgreedy/TaskScheduler.java)
- **Architecture & Responsibility**: Computes minimum CPU intervals to execute uppercase tasks `[A-Z]` subject to identical-task `cooldown`.
- **API Contract**:
  - `public static int leastIntervals(char[] tasks, int cooldown)`
- **Algorithm & Design Trade-offs**: Direct mathematical framing `(maxFreq - 1) * (cooldown + 1) + maxCount` over `int[26]` frequencies floored by `tasks.length`, achieving `O(n)` time and `O(1)` space versus `O(n log 26)` priority-queue simulation.
- **Complexity**: `O(n)` time, `O(1)` fixed `26`-slot table space.
- **Invariants & Failure Guards**: Negative `cooldown` throws `IllegalArgumentException`; `null`/empty `tasks` return `0`.
- **Verification**: Covered in `Batch2Test.testHeapsGreedy()` (`AAABBB, 2` -> `8`).

### 115. JumpGameSolver

- **Source**: [`JumpGameSolver.java`](../../programs/heapsgreedy/JumpGameSolver.java)
- **Architecture & Responsibility**: Solves both reachability (`canJump`) and minimum-hop path length (`minJumps`) in a single linear sweep.
- **API Contract**:
  - `public static boolean canJump(int[] nums)`
  - `public static int minJumps(int[] nums)`
- **Algorithm & Design Trade-offs**: Treats array indices as implicit BFS frontiers (`currentEnd`, `furthest`) advancing hop counter when `i == currentEnd`, outperforming `O(n^2)` DP cleanly.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: `canJump` returns `false` on `null`/empty arrays; `minJumps` guards unreachable targets via `!canJump(nums)` returning `-1`.
- **Verification**: Covered in `Batch2Test.testHeapsGreedy()`.

### 116. GasStationCircuit

- **Source**: [`GasStationCircuit.java`](../../programs/heapsgreedy/GasStationCircuit.java)
- **Architecture & Responsibility**: Finds the valid starting station index to traverse a circular route (`gas[i]`, `cost[i]`).
- **API Contract**:
  - `public static int canCompleteCircuit(int[] gas, int[] cost)`
- **Algorithm & Design Trade-offs**: Accumulates both global net fuel (`totalTank`) and segment fuel (`currentTank`); whenever `currentTank < 0` at `i`, every start in `[startIndex..i]` is provably infeasible, so `startIndex = i + 1` resets in `O(1)`.
- **Complexity**: `O(n)` time, `O(1)` space.
- **Invariants & Failure Guards**: Returns `-1` for `null`/empty/unequal-length arrays or whenever `totalTank < 0`.
- **Verification**: Covered in `Batch2Test.testHeapsGreedy()` (`3`).

### 117. ActivitySelection

- **Source**: [`ActivitySelection.java`](../../programs/heapsgreedy/ActivitySelection.java)
- **Architecture & Responsibility**: Selects a maximum-cardinality subset of mutually compatible `[start, end)` activities represented by immutable `Activity` records.
- **API Contract**:
  - `public record Activity(String name, int start, int end) {}`
  - `public static List<Activity> selectMaxActivities(List<Activity> activities)`
- **Algorithm & Design Trade-offs**: Copies caller's list defensively, sorts ascending by `(end, start)`, and greedily accepts any activity with `act.start >= lastEnd`.
- **Complexity**: `O(n log n)` time, `O(n)` copy/output space.
- **Invariants & Failure Guards**: `null` or empty list returns `List.of()`; `lastEnd` seeded with `Integer.MIN_VALUE`.
- **Verification**: Covered in `Batch2Test.testHeapsGreedy()`.

### 118. FractionalKnapsack

- **Source**: [`FractionalKnapsack.java`](../../programs/heapsgreedy/FractionalKnapsack.java)
- **Architecture & Responsibility**: Maximizes value when items (`Item(weight, value)`) may be taken fractionally.
- **API Contract**:
  - `public record Item(double weight, double value) {}`
  - `public static double maxValue(List<Item> items, double capacity)`
- **Algorithm & Design Trade-offs**: Sorts a defensive copy descending by `value / weight` via `Double.compare` and greedily fills remaining capacity, slicing the final partial item when `remaining < item.weight`.
- **Complexity**: `O(n log n)` time, `O(n)` sorted list space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` for `capacity < 0` or any item with `weight <= 0`; null/empty items or `0` capacity return `0.0`.
- **Verification**: Covered in `Batch2Test.testHeapsGreedy()`.

### 119. MergeKSortedArrays

- **Source**: [`MergeKSortedArrays.java`](../../programs/heapsgreedy/MergeKSortedArrays.java)
- **Architecture & Responsibility**: Merges `k` sorted `int[]` arrays into a single sorted output array.
- **API Contract**:
  - `public static int[] merge(int[][] sortedArrays)`
- **Algorithm & Design Trade-offs**: Stores cursor tuples in private `record Entry(int value, int arrayIdx, int elemIdx)` inside a min-`PriorityQueue`, pre-computes exact output size `totalLength` over non-empty rows, and replaces each popped head with its array's next element.
- **Complexity**: `O(N log k)` time (`N` = total elements across `k` arrays), `O(k)` heap + `O(N)` output space.
- **Invariants & Failure Guards**: Safely skips `null` or empty sub-arrays; `null`/empty outer array yields `new int[0]`.
- **Verification**: Covered in `Batch2Test.testHeapsGreedy()`.

### 120. CandyDistribution

- **Source**: [`CandyDistribution.java`](../../programs/heapsgreedy/CandyDistribution.java)
- **Architecture & Responsibility**: Computes minimum candies allocated such that strictly higher-rated neighbors receive strictly more candies (`>= 1` each).
- **API Contract**:
  - `public static int minCandies(int[] ratings)`
- **Algorithm & Design Trade-offs**: Decouples bidirectional neighbor constraints into two linear sweeps (`1..n-1` enforcing `left < cur`, then `n-2..0` combining `Math.max(candies[i], candies[i + 1] + 1)` while summing `total` inline).
- **Complexity**: `O(n)` time, `O(n)` `candies` array space.
- **Invariants & Failure Guards**: `null` or empty `ratings` returns `0`; every element starts at baseline `1`.
- **Verification**: Covered in `Batch2Test.testHeapsGreedy()` (`{1, 0, 2}` -> `5`).
