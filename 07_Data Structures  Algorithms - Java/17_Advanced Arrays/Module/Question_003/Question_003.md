# Trapping Rain Water

**Question ID:** `6718be5782d2845ec895178d`

## Description

Given n non-negative integers representing an elevation map where the width of each bar is 1, compute how much water it can trap after raining.

## Input Format

The first line contains an integer n (1 ≤ n ≤ 2 × 10^4).

The second line contains n non-negative integers representing the elevation map.

## Output Format

Print a single integer representing the total units of trapped rainwater.

Explanation: Consider the first sample input:

12
0 1 0 2 1 0 1 3 2 1 2 1

Here, n = 12, and the elevation map is represented by the array [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1].

Visual Representation:

After raining, the water trapped between the bars is represented by the spaces filled with water:

- Between indices 1 and 3: 1 unit

- Between indices 3 and 7: 4 units

- Between indices 7 and 10: 1 unit

Total trapped water = 1 + 4 + 1 = 6 units.

## Sample Cases

### Sample Case 1

**Input**
```text
12
0 1 0 2 1 0 1 3 2 1 2 1
```

**Output**
```text
6
```

### Sample Case 2

**Input**
```text
6
4 2 0 3 2 5
```

**Output**
```text
9
```

_6 sample case(s) omitted because the captured values were empty or looked like links/encoded data._

---

**Submitted at:** 2026-12-17 12:08:34Z
