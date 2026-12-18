# Minimum Size Subarray Sum

**Question ID:** `6718852a82d2845ec857e778`

## Description

Given an array of positive integers and a positive integer s, find the minimal length of a contiguous subarray of which the sum is at least s. If there isn't one, return 0 instead.

## Input Format

The first line contains two integers n (1 ≤ n ≤ 10^5) and s (1 ≤ s ≤ 10^9). The second line contains n integers, representing the elements of the array.

## Output Format

Print a single integer, the minimal length of the subarray.

Explanation: Consider the first sample input:

5 11
1 2 3 4 5

Here, n = 5, s = 11, and the array is [1, 2, 3, 4, 5].

Analyzing the array for contiguous subarrays:

- Subarray [1, 2, 3, 4] has a sum of 10, which is less than 11.

- Subarray [2, 3, 4, 5] has a sum of 14, which is greater than or equal to 11, and its length is 4.

- Subarray [3, 4, 5] has a sum of 12, which is greater than or equal to 11, and its length is 3.

- Subarray [4, 5] has a sum of 9, which is less than 11.

- Subarray [5] has a sum of 5, which is less than 11.

The minimal length of a subarray with a sum of at least 11 is 3 ([3, 4, 5]).

## Sample Cases

### Sample Case 1

**Input**
```text
5 11
1 2 3 4 5
```

**Output**
```text
3
```

_5 sample case(s) omitted because the captured values were empty or looked like links/encoded data._

---

**Submitted at:** 2026-12-18 12:09:29Z
