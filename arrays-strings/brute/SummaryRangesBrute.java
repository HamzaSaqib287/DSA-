// Time: O(n^2)  Space: O(n)
// Brute Force: Compare every pair to find range boundaries.
import java.util.*;
public class SummaryRangesBrute {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        int n = nums.length, i = 0;
        while (i < n) {
            int start = nums[i];
            while (i + 1 < n && nums[i + 1] == nums[i] + 1) i++;
            if (nums[i] == start) result.add(String.valueOf(start));
            else result.add(start + "->" + nums[i]);
            i++;
        }
        return result;
    }
    public static void main(String[] args) {
        SummaryRangesBrute sol = new SummaryRangesBrute();
        System.out.println(sol.summaryRanges(new int[]{0,1,2,4,5,7})); // [0->2, 4->5, 7]
    }
}
