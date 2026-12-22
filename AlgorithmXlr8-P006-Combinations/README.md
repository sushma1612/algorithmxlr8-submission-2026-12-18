<p align="center"><img src="https://algorithmxlr8.io/logo-mark.png" width="56" alt="AlgorithmXlr8.io logo" /></p>
<h3 align="center">AlgorithmXlr8.io</h3>
<p align="center"><sub>Solved and synced automatically from <a href="https://algorithmxlr8.io">AlgorithmXlr8.io</a></sub></p>

---

# Combinations

**Difficulty:** `Medium`

## Problem

Given two integers n and k, return all possible combinations of k numbers chosen from the range [1, n].

You may return the answer in any order.

A combination is a set of numbers, so the order inside it does not matter: [1,2] and [2,1] are the same combination and must appear only once.

On LeetCode the combinations can be returned in any order. On this website the answer must be unique, so print every combination on its own line with its numbers in increasing order separated by single spaces, and print the lines in lexicographic order: compare two combinations by their first number, then by their second number, and so on. Numbers are compared as integers, so 1 2 comes before 1 10.

Input format: one line with n and k.

Output format: one combination per line (C(n, k) lines in total), each with its k numbers in increasing order, lines in lexicographic order as described above.

## Examples

### Example 1

**Input**
```
n = 4, k = 2
```
**Output**
```
[[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
```

**Explanation:** There are 4 choose 2 = 6 total combinations. Note that combinations are unordered, i.e., [1,2] and [2,1] are considered to be the same combination.

### Example 2

**Input**
```
n = 1, k = 1
```
**Output**
```
[[1]]
```

**Explanation:** There is 1 choose 1 = 1 total combination.

---

Solved on [AlgorithmXlr8.io](https://algorithmxlr8.io/solve-dsa/combinations).