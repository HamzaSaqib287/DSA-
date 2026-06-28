# Arrays & Strings

## Problem List
| # | Problem | Difficulty | LeetCode |
|---|---------|-----------|----------|
| 1 | Find Closest Number to Zero | Easy | [Link](https://leetcode.com/problems/find-closest-number-to-zero/) |
| 2 | Is Subsequence | Easy | [Link](https://leetcode.com/problems/is-subsequence/) |
| 3 | Summary Ranges | Easy | [Link](https://leetcode.com/problems/summary-ranges/) |
| 4 | Longest Common Prefix | Easy | [Link](https://leetcode.com/problems/longest-common-prefix/) |
| 5 | Best Time to Buy and Sell Stock | Easy | [Link](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) |

## Approach

**Find Closest Number to Zero:** The brute force linearly scans the array keeping track of the element with the smallest absolute value, handling the positive tie-break rule. The optimal version condenses the two conditionals into a single expression for clarity — both run in O(n).

**Is Subsequence:** The brute force advances two pointers through both strings but is written in a way that emphasises matching explicitly. The optimal version simplifies to a clean two-pointer O(n+m) pass that advances `ti` on every step and `si` only on a character match.

**Summary Ranges:** The brute force extends ranges by checking the next element repeatedly. The optimal version uses a `start` index to mark the beginning of each range, iterating in a single O(n) pass.

**Longest Common Prefix:** The brute force compares every string character by character column by column in O(n*m). The optimal version sorts the array lexicographically (O(n log n)) and only compares the first and last strings — if they share a prefix, so does everything in between.

**Best Time to Buy and Sell Stock:** The brute force tries every possible (buy, sell) pair in O(n^2). The optimal version tracks a running minimum price and computes the best profit in a single O(n) pass.

## Complexity Table
| Problem | BF Time | BF Space | Optimal Time | Optimal Space |
|---------|---------|----------|-------------|---------------|
| Find Closest Number to Zero | O(n) | O(1) | O(n) | O(1) |
| Is Subsequence | O(n*m) | O(1) | O(n+m) | O(1) |
| Summary Ranges | O(n^2) | O(n) | O(n) | O(n) |
| Longest Common Prefix | O(n*m) | O(1) | O(n log n) | O(1) |
| Best Time to Buy and Sell Stock | O(n^2) | O(1) | O(n) | O(1) |

## How to Run
```bash
cd arrays-strings/brute
javac FindClosestNumberToZeroBrute.java && java FindClosestNumberToZeroBrute

cd arrays-strings/optimal
javac BestTimeToBuyAndSellStockOptimal.java && java BestTimeToBuyAndSellStockOptimal
```
