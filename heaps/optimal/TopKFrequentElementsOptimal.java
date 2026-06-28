// Time: O(n log k)  Space: O(n)
// Optimal: Min-heap of size k keyed on frequency; keeps only the k most frequent.
import java.util.*;
public class TopKFrequentElementsOptimal {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);
        // min-heap ordered by frequency
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
            (a, b) -> freq.get(a) - freq.get(b));
        for (int key : freq.keySet()) {
            minHeap.offer(key);
            if (minHeap.size() > k) minHeap.poll(); // remove least frequent
        }
        int[] result = new int[k];
        for (int i = k - 1; i >= 0; i--) result[i] = minHeap.poll();
        return result;
    }
    public static void main(String[] args) {
        TopKFrequentElementsOptimal sol = new TopKFrequentElementsOptimal();
        System.out.println(Arrays.toString(sol.topKFrequent(new int[]{1,1,1,2,2,3}, 2))); // [2,1]
    }
}
