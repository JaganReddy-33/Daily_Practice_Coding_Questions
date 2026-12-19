# Maximum Sum of Non-Adjacent Elements

**Question ID:** `671883b9a469776a002dcf15`

## Description

Given an array of integers, find the maximum sum of non-adjacent elements. The elements of the array can be 0 or negative.

## Input Format

The first line contains an integer n (1 ≤ n ≤ 10^5), the number of elements in the array. The second line contains n integers, representing the elements of the array.

## Output Format

Print a single integer, the maximum sum of non-adjacent elements.

Explanation

Consider the first sample input:

6
3 2 5 10 7

Here, n = 6, and the array is [3, 2, 5, 10, 7].

Analyzing the array for non-adjacent elements:

- Selecting elements 3, 5, and 7 gives a sum of 15.

- Selecting elements 3 and 10 gives a sum of 13.

- Selecting elements 2 and 10 gives a sum of 12.

- Selecting elements 2, 10, and 7 is invalid since 2 and 10 are adjacent.

The maximum sum of non-adjacent elements is 15.

## Sample Cases

### Sample Case 1

**Input**
```text
5
3 2 5 10 7
```

**Output**
```text
15
```

_5 sample case(s) omitted because the captured values were empty or looked like links/encoded data._

---

**Submitted at:** 2026-12-19 11:55:57Z
