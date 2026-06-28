// Time: O(n^2 log n)  Space: O(1)
// Brute Force: Sort on every iteration, smash the two heaviest stones.
import java.util.Arrays;
public class LastStoneWeightBrute {
    public int lastStoneWeight(int[] stones) {
        int n = stones.length;
        // convert to list-like using array
        java.util.ArrayList<Integer> list = new java.util.ArrayList<>();
        for (int s : stones) list.add(s);
        while (list.size() > 1) {
            list.sort(null);
            int y = list.remove(list.size() - 1);
            int x = list.remove(list.size() - 1);
            if (y != x) list.add(y - x);
        }
        return list.isEmpty() ? 0 : list.get(0);
    }
    public static void main(String[] args) {
        LastStoneWeightBrute sol = new LastStoneWeightBrute();
        System.out.println(sol.lastStoneWeight(new int[]{2,7,4,1,8,1})); // 1
    }
}
