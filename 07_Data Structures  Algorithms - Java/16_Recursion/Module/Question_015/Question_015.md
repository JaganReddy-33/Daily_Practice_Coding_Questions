# Josephus Problem

**Question ID:** `66f575738a244449799bf669`

## Description

There are n friends sitting in a circle and numbered from 1 to n in clockwise order. The friends are playing a game with the following rules:

1. Start at the 1st friend.

2. Count the next k friends in the clockwise direction, including the friend you started at. The counting wraps around the circle.

3. The last friend you counted leaves the circle and loses the game.

4. If more than one friend remains, go back to step 2 starting from the friend immediately clockwise of the one who just lost.

5. If only one friend is left, that friend wins the game. Given the number of friends n and an integer k, return the winner of the game.

## Input Format

Two integers n and k (1 ≤ n ≤ 1000, 1 ≤ k ≤ 1000).

## Output Format

Return the winning friend's number.

## Sample Cases

### Sample Case 1

**Input**
```text
5 2
```

**Output**
```text
3
```

### Sample Case 2

**Input**
```text
7 3
```

**Output**
```text
4
```

_5 sample case(s) omitted because the captured values were empty or looked like links/encoded data._

---

**Submitted at:** 2026-12-16 12:07:34Z
