# Maximize Sum of Array After K Negations

**Question ID:** `67188708a469776a004011fe`

## Description

Given an array of integers, you can perform at most k negations of the elements in the array. Write a function to maximize the sum of the array after performing the negations.

## Input Format

The first line contains two integers n and k (1 ≤ n ≤ 10^5, 0 ≤ k ≤ 10^9). The second line contains n integers, representing the elements of the array.

## Output Format

Print a single integer, the maximum possible sum.

Explanation: Consider the first sample input:

4 1
4 2 3 -1

Here, n = 4, k = 1, and the array is [4, 2, 3, -1].

Possible negation operations:

- Negate -1 to become 1, resulting in the array [4, 2, 3, 1]. The sum is 4 + 2 + 3 + 1 = 10.

Since only one negation is allowed (k = 1), the maximum possible sum is 10.

## Sample Cases

### Sample Case 1

**Input**
```text
4 1
4 2 3 -1
```

**Output**
```text
10
```

_5 sample case(s) omitted because the captured values were empty or looked like links/encoded data._

---

**Submitted at:** 2026-12-19 11:59:11Z
