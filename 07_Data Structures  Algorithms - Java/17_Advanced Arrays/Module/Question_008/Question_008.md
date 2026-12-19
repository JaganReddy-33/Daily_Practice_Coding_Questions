# Subarray Product Less Than K

**Question ID:** `67188588a469776a0037b0e8`

## Description

Given an array of integers and an integer k, find the number of contiguous subarrays where the product of all the elements in the subarray is less than k.

## Input Format

The first line contains two integers n (1 ≤ n ≤ 10^5) and k (1 ≤ k ≤ 10^9). The second line contains n integers, representing the elements of the array.

## Output Format

Print a single integer, the count of subarrays.

Explanation: Consider the first sample input:

5 100
10 5 2 6 8

Here, n = 5, k = 100, and the array is [10, 5, 2, 6, 8].

Analyzing the array for contiguous subarrays with a product less than 100:

- Subarrays starting at index 0:

- [10] → Product = 10 < 100 → Valid

- [10, 5] → Product = 50 < 100 → Valid

- [10, 5, 2] → Product = 100 ≮ 100 → Invalid

- [10, 5, 2, 6] → Product = 600 ≮ 100 → Invalid

- [10, 5, 2, 6, 8] → Product = 4800 ≮ 100 → Invalid

- Subarrays starting at index 1:

- [5] → Product = 5 < 100 → Valid

- [5, 2] → Product = 10 < 100 → Valid

- [5, 2, 6] → Product = 60 < 100 → Valid

- [5, 2, 6, 8] → Product = 480 ≮ 100 → Invalid

- Subarrays starting at index 2:

- [2] → Product = 2 < 100 → Valid

- [2, 6] → Product = 12 < 100 → Valid

- [2, 6, 8] → Product = 96 < 100 → Valid

- Subarrays starting at index 3:

- [6] → Product = 6 < 100 → Valid

- [6, 8] → Product = 48 < 100 → Valid

- Subarrays starting at index 4:

- [8] → Product = 8 < 100 → Valid

Total valid subarrays: 11

## Sample Cases

### Sample Case 1

**Input**
```text
5 100
10 5 2 6 8
```

**Output**
```text
11
```

_5 sample case(s) omitted because the captured values were empty or looked like links/encoded data._

---

**Submitted at:** 2026-12-19 11:55:43Z
