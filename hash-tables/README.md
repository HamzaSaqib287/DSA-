# Hash Tables

## Problem List
| # | Problem | Difficulty | LeetCode |
|---|---------|-----------|----------|
| 1 | Contains Duplicate | Easy | [Link](https://leetcode.com/problems/contains-duplicate/) |
| 2 | Two Sum | Easy | [Link](https://leetcode.com/problems/two-sum/) |
| 3 | Maximum Number of Balloons | Easy | [Link](https://leetcode.com/problems/maximum-number-of-balloons/) |
| 4 | Valid Anagram | Easy | [Link](https://leetcode.com/problems/valid-anagram/) |
| 5 | Group Anagrams | Medium | [Link](https://leetcode.com/problems/group-anagrams/) |

## Approach

**Contains Duplicate:** The brute force sorts the array (O(n log n)) and checks adjacent elements. The optimal version inserts each element into a HashSet, returning true immediately if `.add()` returns false — O(n) time with O(n) extra space.

**Two Sum:** The brute force checks every pair in O(n^2). The optimal version stores each element's complement in a HashMap and resolves in a single pass — O(n).

**Maximum Number of Balloons:** The brute force manually counts b, a, l, o, n using individual variables. The optimal version uses a 26-length frequency array, which is cleaner and still O(n).

**Valid Anagram:** The brute force sorts both strings (O(n log n)) and compares. The optimal version uses a single frequency array, incrementing for `s` and decrementing for `t`, checking all entries are zero — O(n).

**Group Anagrams:** The brute force compares every pair of sorted strings in O(n^2 * k). The optimal version sorts each word as a key and groups them in a HashMap — O(n * k log k).

## Complexity Table
| Problem | BF Time | BF Space | Optimal Time | Optimal Space |
|---------|---------|----------|-------------|---------------|
| Contains Duplicate | O(n log n) | O(1) | O(n) | O(n) |
| Two Sum | O(n^2) | O(1) | O(n) | O(n) |
| Maximum Number of Balloons | O(n) | O(1) | O(n) | O(1) |
| Valid Anagram | O(n log n) | O(n) | O(n) | O(1) |
| Group Anagrams | O(n^2 * k) | O(n) | O(n * k log k) | O(n) |

## How to Run
```bash
cd hash-tables/optimal
javac TwoSumOptimal.java && java TwoSumOptimal
javac GroupAnagramsOptimal.java && java GroupAnagramsOptimal
```
