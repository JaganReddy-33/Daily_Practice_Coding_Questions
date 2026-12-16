# Repeat and Missing Number Array

**Question ID:** `6718be2ba469776a0070e411`

## Description

You are given a read-only array of n integers from 1 to n.

Each integer appears exactly once, except for: A, which appears twice, and B, which is missing.

Your task is to return the two integers, A and B. The value of A should precede B in the output.

Your algorithm should have a linear runtime complexity O(n) and should not use extra memory.

Take care of overflow situations by properly type-casting integers to long where necessary, especially if n is large (up to 10^5).

## Input Format

The first line contains an integer n (2 ≤ n ≤ 10^5). The second line contains n integers, representing the elements of the array.

## Output Format

Print an array containing the two integers [A, B].

## Sample Cases

### Sample Case 1

**Input**
```text
5
3 1 2 5 3
```

**Output**
```text
[3, 4]
```

### Sample Case 2

**Input**
```text
2
1 1
```

**Output**
```text
[1, 2]
```

_6 sample case(s) omitted because the captured values were empty or looked like links/encoded data._

---

**Submitted at:** 2026-12-16 12:08:15Z
