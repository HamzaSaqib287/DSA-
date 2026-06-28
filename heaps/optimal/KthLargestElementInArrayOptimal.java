// Time: O(n log k)  Space: O(k)
// Optimal: Min-heap of size k; root is always the k-th largest element.
import java.util.PriorityQueue;
public class KthLargestElementInArrayOptimal {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // default min-heap
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) minHeap.poll(); // remove smallest, keep top k
        }
        return minHeap.peek(); // smallest among top-k = k-th largest
    }
    public static void main(String[] args) {
        KthLargestElementInArrayOptimal sol = new KthLargestElementInArrayOptimal();
        System.out.println(sol.findKthLargest(new int[]{3,2,1,5,6,4}, 2)); // 5
        System.out.println(sol.findKthLargest(new int[]{3,2,3,1,2,4,5,5,6}, 4)); // 4
    }
}
