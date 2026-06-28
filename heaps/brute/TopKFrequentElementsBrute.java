// Time: O(n log n)  Space: O(n)
// Brute Force: Count frequencies with a HashMap, sort entries by frequency descending.
import java.util.*;
public class TopKFrequentElementsBrute {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);
        List<Map.Entry<Integer,Integer>> list = new ArrayList<>(freq.entrySet());
        list.sort((a, b) -> b.getValue() - a.getValue());
        int[] result = new int[k];
        for (int i = 0; i < k; i++) result[i] = list.get(i).getKey();
        return result;
    }
    public static void main(String[] args) {
        TopKFrequentElementsBrute sol = new TopKFrequentElementsBrute();
        System.out.println(Arrays.toString(sol.topKFrequent(new int[]{1,1,1,2,2,3}, 2))); // [1,2]
    }
}
