# Find Kth Bit

**Question ID:** `66d16ed741efdf6e728e2baf`

## Description

To find the Kth bit (0-indexed) in the binary representation of a given number n, first convert the number into its binary form. Then, count the bits from right to left, starting at 0 for the rightmost bit. The Kth bit is simply the bit located at position K in this binary sequence, where the bit can either be 0 or 1.

For example, if n=13 (which is 1101 in binary) and you are looking for the 2nd bit, you would get 1, as it is the third bit from the right.

## Input Format

First line contains an integer which represents n.

Second line contains an integer which represents k.

## Output Format

The Kth bit of n.

## Sample Cases

### Sample Case 1

**Input**
```text
13
2
```

**Output**
```text
1
```

### Sample Case 2

**Input**
```text
5
1
```

**Output**
```text
0
```

_5 sample case(s) omitted because the captured values were empty or looked like links/encoded data._

---

**Submitted at:** 2026-12-08 12:12:29Z
