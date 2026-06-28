# Two Pointers

## Problem List
| # | Problem | Difficulty | LeetCode |
|---|---------|-----------|----------|
| 1 | Reverse String | Easy | [Link](https://leetcode.com/problems/reverse-string/) |
| 2 | Valid Palindrome | Easy | [Link](https://leetcode.com/problems/valid-palindrome/) |
| 3 | Container With Most Water | Medium | [Link](https://leetcode.com/problems/container-with-most-water/) |

## Approach

**Reverse String:** The brute force copies characters into an auxiliary array in reverse, then writes them back — O(n) space. The optimal version swaps from both ends using two pointers, needing only O(1) extra space.

**Valid Palindrome:** The brute force filters the string into a cleaned copy and compares it to its reverse — O(n) space. The optimal version uses two pointers from both ends of the original string, skipping non-alphanumeric characters in-place — O(1) space.

**Container With Most Water:** The brute force tries every pair of lines in O(n^2). The optimal two-pointer approach always moves the shorter side inward because the area is constrained by the minimum height, ensuring we never miss the maximum — O(n).

## Complexity Table
| Problem | BF Time | BF Space | Optimal Time | Optimal Space |
|---------|---------|----------|-------------|---------------|
| Reverse String | O(n) | O(n) | O(n) | O(1) |
| Valid Palindrome | O(n) | O(n) | O(n) | O(1) |
| Container With Most Water | O(n^2) | O(1) | O(n) | O(1) |

## How to Run
```bash
cd two-pointers/brute
javac ContainerWithMostWaterBrute.java && java ContainerWithMostWaterBrute

cd two-pointers/optimal
javac ContainerWithMostWaterOptimal.java && java ContainerWithMostWaterOptimal
```
