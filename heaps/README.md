# Heaps (Priority Queues)

## Problem List
| # | Problem | Difficulty | LeetCode |
|---|---------|-----------|----------|
| 1 | Last Stone Weight | Easy | [Link](https://leetcode.com/problems/last-stone-weight/) |
| 2 | Kth Largest Element in Array | Medium | [Link](https://leetcode.com/problems/kth-largest-element-in-an-array/) |
| 3 | Top K Frequent Elements | Medium | [Link](https://leetcode.com/problems/top-k-frequent-elements/) |

## Approach

**Last Stone Weight:** The brute force sorts the list on every iteration (O(n^2 log n)). The optimal version uses a max-heap (PriorityQueue with `reverseOrder`); each smash operation is O(log n), giving O(n log n) overall.

**Kth Largest Element:** The brute force sorts the array and indexes at `n-k` — O(n log n). The optimal min-heap of size k keeps only the k largest elements seen; its root is always the k-th largest — O(n log k) time, O(k) space.

**Top K Frequent Elements:** The brute force counts frequencies and sorts all entries — O(n log n). The optimal version uses a min-heap of size k keyed on frequency, adding entries and evicting the least frequent when size exceeds k — O(n log k).

## Complexity Table
| Problem | BF Time | BF Space | Optimal Time | Optimal Space |
|---------|---------|----------|-------------|---------------|
| Last Stone Weight | O(n^2 log n) | O(n) | O(n log n) | O(n) |
| Kth Largest Element | O(n log n) | O(1) | O(n log k) | O(k) |
| Top K Frequent Elements | O(n log n) | O(n) | O(n log k) | O(n) |

## How to Run
```bash
cd heaps/brute
javac LastStoneWeightBrute.java && java LastStoneWeightBrute

cd heaps/optimal
javac KthLargestElementInArrayOptimal.java && java KthLargestElementInArrayOptimal
javac TopKFrequentElementsOptimal.java && java TopKFrequentElementsOptimal
```
