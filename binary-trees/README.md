# Binary Trees

## Problem List
| # | Problem | Difficulty | LeetCode |
|---|---------|-----------|----------|
| 1 | Invert Binary Tree | Easy | [Link](https://leetcode.com/problems/invert-binary-tree/) |
| 2 | Maximum Depth of Binary Tree | Easy | [Link](https://leetcode.com/problems/maximum-depth-of-binary-tree/) |
| 3 | Kth Smallest Element in a BST | Medium | [Link](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) |
| 4 | Diameter of Binary Tree | Easy | [Link](https://leetcode.com/problems/diameter-of-binary-tree/) |
| 5 | Validate Binary Search Tree | Medium | [Link](https://leetcode.com/problems/validate-binary-search-tree/) |
| 6 | Implement Trie (Prefix Tree) | Medium | [Link](https://leetcode.com/problems/implement-trie-prefix-tree/) |
| 7 | Minimum Absolute Difference in BST | Easy | [Link](https://leetcode.com/problems/minimum-absolute-difference-in-bst/) |

## Approach

**Invert Binary Tree:** The brute force uses iterative BFS with a queue. The optimal solution is a recursive DFS — one line elegantly inverts the entire tree in O(n) with O(h) stack space.

**Maximum Depth of Binary Tree:** The brute force counts levels via BFS. The optimal DFS computes depth as `1 + max(left, right)` in O(n) and O(h) space.

**Kth Smallest in BST:** The brute force collects all inorder values then indexes into the list — O(n) time and space. The optimal version uses an iterative inorder stack and stops immediately at the k-th element — O(k) time, O(h) space.

**Diameter of Binary Tree:** The brute force recomputes heights from scratch for every node — O(n^2). The optimal DFS computes heights and updates a global diameter variable in a single pass — O(n).

**Validate BST:** The brute force collects inorder values and verifies they are strictly increasing. The optimal DFS passes min/max bounds down the recursion, catching violations without collecting all values — O(n), O(h) space.

**Implement Trie:** The brute force stores words in a list with O(n*L) search. The optimal solution uses a TrieNode with a 26-child array providing O(L) insert/search/startsWith.

**Minimum Absolute Difference in BST:** The brute force collects all inorder values and compares every pair — O(n^2). The optimal solution uses an inorder traversal with a `prev` pointer; the minimum difference in a BST always occurs between adjacent inorder nodes — O(n).

## Complexity Table
| Problem | BF Time | BF Space | Optimal Time | Optimal Space |
|---------|---------|----------|-------------|---------------|
| Invert Binary Tree | O(n) | O(n) | O(n) | O(h) |
| Maximum Depth | O(n) | O(n) | O(n) | O(h) |
| Kth Smallest in BST | O(n) | O(n) | O(k) | O(h) |
| Diameter | O(n^2) | O(h) | O(n) | O(h) |
| Validate BST | O(n) | O(n) | O(n) | O(h) |
| Implement Trie | O(n*L) | O(n) | O(L) | O(n*L) |
| Min Abs Diff BST | O(n^2) | O(n) | O(n) | O(h) |

## How to Run
```bash
cd binary-trees/optimal
javac ImplementTrieOptimal.java && java ImplementTrieOptimal
javac DiameterOfBinaryTreeOptimal.java && java DiameterOfBinaryTreeOptimal
```
