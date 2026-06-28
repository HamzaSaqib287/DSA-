// Time: O(n)  Space: O(n)
// Optimal: Single pass with a start pointer — no redundant comparisons.
import java.util.*;
public class SummaryRangesOptimal {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        int i = 0, n = nums.length;
        while (i < n) {
            int start = i;
            // extend range as long as consecutive
            while (i + 1 < n && nums[i + 1] == nums[i] + 1) i++;
            if (i == start) result.add(String.valueOf(nums[start]));
            else result.add(nums[start] + "->" + nums[i]);
            i++;
        }
        return result;
    }
    public static void main(String[] args) {
        SummaryRangesOptimal sol = new SummaryRangesOptimal();
        System.out.println(sol.summaryRanges(new int[]{0,1,2,4,5,7})); // [0->2, 4->5, 7]
        System.out.println(sol.summaryRanges(new int[]{0,2,3,4,6,8,9})); // [0, 2->4, 6, 8->9]
    }
}
