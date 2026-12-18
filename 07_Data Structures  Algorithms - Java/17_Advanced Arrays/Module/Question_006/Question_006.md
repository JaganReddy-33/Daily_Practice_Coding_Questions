# Count Distinct Elements in Every Window of Size K

**Question ID:** `67188482a469776a00321754`

## Description

Given an array of integers and a number k, find the count of distinct elements in every window of size k.

## Input Format

The first line contains two integers n and k (1 ≤ k ≤ n ≤ 10^5). The second line contains n integers, representing the elements of the array.

## Output Format

Print n - k + 1 integers, where the i^th integer is the count of distinct elements in the i^th window.

Explanation:

Consider the first sample input:

7 4
1 2 1 3 4 2 3

Here, n = 7, and the array is [1, 2, 1, 3, 4, 2, 3]. We need to find the count of distinct elements in every window of size 4.

- Window 1: [1, 2, 1, 3]

- Distinct elements: 1, 2, 3

- Count: 3

- Window 2: [2, 1, 3, 4]

- Distinct elements: 1, 2, 3, 4

- Count: 4

- Window 3: [1, 3, 4, 2]

- Distinct elements: 1, 2, 3, 4

- Count: 4

- Window 4: [3, 4, 2, 3]

- Distinct elements: 2, 3, 4

- Count: 3

## Sample Cases

### Sample Case 1

**Input**
```text
7 4
1 2 1 3 4 2 3
```

**Output**
```text
3 4 4 3
```

_5 sample case(s) omitted because the captured values were empty or looked like links/encoded data._

---

**Submitted at:** 2026-12-18 12:09:01Z
