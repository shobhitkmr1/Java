# System Designs — Package 11: Intervals & Sweep Line (`programs/intervals/`)

[<- Back to Master System Design](../SYSTEM_DESIGN.md) | [<- Back to README](../../README.md)

This module implements **10 interval scheduling and sweep-line algorithms**, using non-mutating defensive `.clone()` copies before sorting, greedy end-time scheduling, two-pointer sorted scans, min-heap active-interval tracking, and prefix difference arrays.

```mermaid
flowchart LR
    IV["intervals Package"] --> Merge["Sort by Start + Sweep: 101. MergeIntervals / 104. MeetingRooms / 108. EmployeeFreeTime"]
    IV --> Linear["Pre-Sorted Two-Pointer & Group Scan: 102. InsertInterval / 105. IntervalIntersection / 106. SummaryRanges"]
    IV --> Greedy["Greedy Finish-Time Selection: 103. NonOverlappingIntervals / 107. MinimumArrowsBalloons"]
    IV --> Diff["Prefix Difference Arrays: 109. CarPoolingCheck / 110. CorporateFlightBookings"]
```

## Package Index

| # | Class | Core Technique | Time Complexity | Space Complexity | Source |
|---|-------|----------------|-----------------|------------------|--------|
| 101 | [`MergeIntervals`](#101-mergeintervals) | Clone + sort start + extend | `O(n log n)` | `O(n)` | [`MergeIntervals.java`](../../programs/intervals/MergeIntervals.java) |
| 102 | [`InsertInterval`](#102-insertinterval) | 3-phase linear sorted sweep | `O(n)` | `O(n)` | [`InsertInterval.java`](../../programs/intervals/InsertInterval.java) |
| 103 | [`NonOverlappingIntervals`](#103-nonoverlappingintervals) | Sort by end + greedy keep | `O(n log n)` | `O(n)` copy | [`NonOverlappingIntervals.java`](../../programs/intervals/NonOverlappingIntervals.java) |
| 104 | [`MeetingRooms`](#104-meetingrooms) | Start sort + min-heap end times | `O(n log n)` | `O(n)` | [`MeetingRooms.java`](../../programs/intervals/MeetingRooms.java) |
| 105 | [`IntervalIntersection`](#105-intervalintersection) | Two-pointer `[maxStart, minEnd]` | `O(n + m)` | `O(n + m)` output | [`IntervalIntersection.java`](../../programs/intervals/IntervalIntersection.java) |
| 106 | [`SummaryRanges`](#106-summaryranges) | Contiguous run detector | `O(n)` | `O(n)` output | [`SummaryRanges.java`](../../programs/intervals/SummaryRanges.java) |
| 107 | [`MinimumArrowsBalloons`](#107-minimumarrowsballoons) | Sort by right edge + shot | `O(n log n)` | `O(n)` copy | [`MinimumArrowsBalloons.java`](../../programs/intervals/MinimumArrowsBalloons.java) |
| 108 | [`EmployeeFreeTime`](#108-employeefreetime) | Flatten + sort + gap emit | `O(N log N)` | `O(N)` | [`EmployeeFreeTime.java`](../../programs/intervals/EmployeeFreeTime.java) |
| 109 | [`CarPoolingCheck`](#109-carpoolingcheck) | Location-indexed difference array | `O(T + maxStop)` | `O(maxStop)` | [`CarPoolingCheck.java`](../../programs/intervals/CarPoolingCheck.java) |
| 110 | [`CorporateFlightBookings`](#110-corporateflightbookings) | In-place prefix sum diff array | `O(B + F)` | `O(F)` | [`CorporateFlightBookings.java`](../../programs/intervals/CorporateFlightBookings.java) |

---

### 101. MergeIntervals

- **Source**: [`MergeIntervals.java`](../../programs/intervals/MergeIntervals.java)
- **Architecture & Responsibility**: Consolidates overlapping closed `[start, end]` intervals into sorted disjoint intervals.
- **API Contract**:
  - `public static int[][] merge(int[][] intervals)`
- **Algorithm & Design Trade-offs**: Clones inner `int[]` rows via `Arrays.stream(intervals).map(int[]::clone)` prior to sorting by `(start, end)`, preserving caller input immutability while merging overlaps (`sorted[i][0] <= current[1]`).
- **Complexity**: `O(n log n)` time, `O(n)` cloned/output space.
- **Invariants & Failure Guards**: `null` input returns `new int[0][0]`; length `<= 1` short-circuits immediately.
- **Verification**: Covered in `Batch2Test.testIntervals()`.

### 102. InsertInterval

- **Source**: [`InsertInterval.java`](../../programs/intervals/InsertInterval.java)
- **Architecture & Responsibility**: Inserts `newInterval` into an already sorted disjoint array and merges any overlapped neighbors without re-sorting.
- **API Contract**:
  - `public static int[][] insert(int[][] intervals, int[] newInterval)`
- **Algorithm & Design Trade-offs**: Executes three sequential loops in `O(n)`: before-overlap copy (cloned), overlap expansion (`min(start)`, `max(end)`), and after-overlap copy, beating `O(n log n)` full re-merge.
- **Complexity**: `O(n)` time, `O(n)` output space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `newInterval == null || newInterval.length != 2`; handles `intervals == null` safely (`n = 0`).
- **Verification**: Covered in `Batch2Test.testIntervals()`.

### 103. NonOverlappingIntervals

- **Source**: [`NonOverlappingIntervals.java`](../../programs/intervals/NonOverlappingIntervals.java)
- **Architecture & Responsibility**: Computes the minimum number of intervals to remove so the remainder are pairwise disjoint (touching endpoints `prevEnd == nextStart` allowed).
- **API Contract**:
  - `public static int minRemovals(int[][] intervals)`
- **Algorithm & Design Trade-offs**: Sorts defensively cloned intervals by ascending finish coordinate `iv[1]` and greedily counts maximum non-overlapping intervals (`sorted[i][0] >= lastEnd`), returning `length - kept`.
- **Complexity**: `O(n log n)` time, `O(n)` cloned slice space.
- **Invariants & Failure Guards**: `null` or `length <= 1` cleanly returns `0`.
- **Verification**: Covered in `Batch2Test.testIntervals()` (`1`).

### 104. MeetingRooms

- **Source**: [`MeetingRooms.java`](../../programs/intervals/MeetingRooms.java)
- **Architecture & Responsibility**: Answers both single-person attendance feasibility and minimum simultaneous conference rooms required.
- **API Contract**:
  - `public static boolean canAttendAll(int[][] meetings)`
  - `public static int minMeetingRooms(int[][] meetings)`
- **Algorithm & Design Trade-offs**: `canAttendAll` checks adjacent start/end pairs after start-sorting; `minMeetingRooms` maintains active meeting end times in a `PriorityQueue<Integer>` min-heap, reusing the earliest ending room whenever `endTimes.peek() <= m[0]`.
- **Complexity**: `O(n log n)` time, `O(n)` heap/sorted array space.
- **Invariants & Failure Guards**: `null` or `<= 1` returns `true` for attendance; `null` or empty returns `0` rooms.
- **Verification**: Covered in `Batch2Test.testIntervals()`.

### 105. IntervalIntersection

- **Source**: [`IntervalIntersection.java`](../../programs/intervals/IntervalIntersection.java)
- **Architecture & Responsibility**: Computes all closed intersections between two pre-sorted disjoint interval lists.
- **API Contract**:
  - `public static int[][] intersect(int[][] first, int[][] second)`
- **Algorithm & Design Trade-offs**: Two pointers compare `[max(start), min(end)]`, emit whenever `start <= end` (preserving single-point touches like `[5, 5]`), and advance whichever interval ends earlier (`first[i][1] < second[j][1] ? i++ : j++`).
- **Complexity**: `O(n + m)` time, `O(min(n, m))` worst-case extra space (`O(n + m)` max intersections).
- **Invariants & Failure Guards**: Null input on either side returns `new int[0][0]`.
- **Verification**: Covered in `Batch2Test.testIntervals()` (`{{1,2},{5,5},{8,10}}`).

### 106. SummaryRanges

- **Source**: [`SummaryRanges.java`](../../programs/intervals/SummaryRanges.java)
- **Architecture & Responsibility**: Compresses ascending unique integers into `"start->end"` or `"singleton"` tokens.
- **API Contract**:
  - `public static List<String> summarize(int[] sortedUnique)`
- **Algorithm & Design Trade-offs**: Single scan marks run end when `i == length - 1` or `sortedUnique[i] + 1 != sortedUnique[i + 1]`, emitting single integers without `"->"` and advancing `start` immediately.
- **Complexity**: `O(n)` time, `O(n)` output list space.
- **Invariants & Failure Guards**: Null or empty input returns empty `List`.
- **Verification**: Covered in `Batch2Test.testIntervals()`.

### 107. MinimumArrowsBalloons

- **Source**: [`MinimumArrowsBalloons.java`](../../programs/intervals/MinimumArrowsBalloons.java)
- **Architecture & Responsibility**: Computes minimum vertical shots at `x` intersecting all closed horizontal targets `[xStart, xEnd]`.
- **API Contract**:
  - `public static int findMinArrows(int[][] points)`
- **Algorithm & Design Trade-offs**: Sorts cloned intervals ascending by right endpoint `p[1]` using `Comparator.comparingInt`, avoiding `(a, b) -> a[1] - b[1]` subtraction overflow! Places arrows greedily at `arrowX = sorted[0][1]` and triggers a new shot whenever `sorted[i][0] > arrowX`.
- **Complexity**: `O(n log n)` time, `O(n)` copy space.
- **Invariants & Failure Guards**: Null or empty `points` yields `0`.
- **Verification**: Covered in `Batch2Test.testIntervals()` (`2`).

### 108. EmployeeFreeTime

- **Source**: [`EmployeeFreeTime.java`](../../programs/intervals/EmployeeFreeTime.java)
- **Architecture & Responsibility**: Identifies finite intervals `[gapStart, gapEnd]` during which every employee schedule is free.
- **API Contract**:
  - `public static List<int[]> findCommonFreeTime(List<List<int[]>> schedules)`
- **Algorithm & Design Trade-offs**: Flattens all cloned non-null busy intervals across employees, sorts by `(start, end)`, tracks running busy envelope `maxEnd`, and emits `[maxEnd, cur[0]]` whenever `cur[0] > maxEnd`.
- **Complexity**: `O(N log N)` where `N` is total intervals across schedules; `O(N)` buffer space.
- **Invariants & Failure Guards**: Null outer list, null inner employee schedules, or `<= 1` total intervals return `List.of()`.
- **Verification**: Covered in `Batch2Test.testIntervals()` (`[3, 4]`).

### 109. CarPoolingCheck

- **Source**: [`CarPoolingCheck.java`](../../programs/intervals/CarPoolingCheck.java)
- **Architecture & Responsibility**: Verifies whether passenger load along linear stops `0..maxStop` ever exceeds vehicle `capacity`.
- **API Contract**:
  - `public static boolean canCompleteTrips(int[][] trips, int capacity)`
- **Algorithm & Design Trade-offs**: Uses a stop-indexed difference array `delta[maxStop + 1]` (`+passengers` at `from`, `-passengers` at `to`, letting drop-offs happen cleanly before pickups at the same stop) instead of `O(T log T)` event sorting.
- **Complexity**: `O(T + maxStop)` time, `O(maxStop)` space.
- **Invariants & Failure Guards**: Throws `IllegalArgumentException` if `capacity < 0`; null/empty trips return `true`.
- **Verification**: Covered in `Batch2Test.testIntervals()` (capacity `4` -> `false`, capacity `5` -> `true`).

### 110. CorporateFlightBookings

- **Source**: [`CorporateFlightBookings.java`](../../programs/intervals/CorporateFlightBookings.java)
- **Architecture & Responsibility**: Aggregates `1`-indexed seat reservation ranges `[firstFlight, lastFlight, seats]` into per-flight totals `0..flights-1`.
- **API Contract**:
  - `public static int[] computeSeats(int[][] bookings, int flights)`
- **Algorithm & Design Trade-offs**: Records sparse `O(1)` endpoints in `diff[flights]` and sweeps once left-to-right (`diff[i] += diff[i - 1]`), avoiding `O(bookings * flights)` nested loops.
- **Complexity**: `O(bookings.length + flights)` time, `O(flights)` result array (no extra array allocated).
- **Invariants & Failure Guards**: Negative `flights` throws `IllegalArgumentException`; `endIdx + 1 == flights` skips trailing decrement safely; `bookings == null` returns zero-filled `int[flights]`.
- **Verification**: Covered in `Batch2Test.testIntervals()` (`{10, 55, 45, 25, 25}`).
