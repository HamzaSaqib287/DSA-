// Time: O(n log n)  Space: O(n)
// Optimal: Max-heap (negate values for Java's min-heap); each smash is O(log n).
import java.util.Collections;
import java.util.PriorityQueue;
public class LastStoneWeightOptimal {
    public int lastStoneWeight(int[] stones) {
        // Java PriorityQueue is min-heap; negate to simulate max-heap
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int s : stones) maxHeap.offer(s);
        while (maxHeap.size() > 1) {
            int y = maxHeap.poll(); // heaviest
            int x = maxHeap.poll(); // second heaviest
            if (y != x) maxHeap.offer(y - x);
        }
        return maxHeap.isEmpty() ? 0 : maxHeap.poll();
    }
    public static void main(String[] args) {
        LastStoneWeightOptimal sol = new LastStoneWeightOptimal();
        System.out.println(sol.lastStoneWeight(new int[]{2,7,4,1,8,1})); // 1
    }
}
