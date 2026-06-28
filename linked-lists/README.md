# Linked Lists

## Problem List
| # | Problem | Difficulty | LeetCode |
|---|---------|-----------|----------|
| 1 | Remove Duplicates from Sorted List | Easy | [Link](https://leetcode.com/problems/remove-duplicates-from-sorted-list/) |
| 2 | Linked List Cycle | Easy | [Link](https://leetcode.com/problems/linked-list-cycle/) |
| 3 | Merge Two Sorted Lists | Easy | [Link](https://leetcode.com/problems/merge-two-sorted-lists/) |

## Approach

**Remove Duplicates from Sorted List:** The brute force collects unique values into an ArrayList and rebuilds the list — O(n) space. The optimal version iterates with one pointer and skips duplicate nodes in-place without any extra allocation — O(1) space.

**Linked List Cycle:** The brute force stores every visited node in a HashSet — O(n) space. Floyd's cycle detection algorithm (fast/slow pointers) detects a cycle in O(n) time using only O(1) space: if a cycle exists the fast and slow pointers will eventually meet.

**Merge Two Sorted Lists:** The brute force collects all values, sorts them, and builds a new list — O(n log n). The optimal two-pointer merge links existing nodes in sorted order in a single O(n) pass with O(1) extra space.

## Complexity Table
| Problem | BF Time | BF Space | Optimal Time | Optimal Space |
|---------|---------|----------|-------------|---------------|
| Remove Duplicates | O(n) | O(n) | O(n) | O(1) |
| Linked List Cycle | O(n) | O(n) | O(n) | O(1) |
| Merge Two Sorted Lists | O(n log n) | O(n) | O(n) | O(1) |

## How to Run
```bash
cd linked-lists/optimal
javac LinkedListCycleOptimal.java && java LinkedListCycleOptimal
javac MergeTwoSortedListsOptimal.java && java MergeTwoSortedListsOptimal
```
