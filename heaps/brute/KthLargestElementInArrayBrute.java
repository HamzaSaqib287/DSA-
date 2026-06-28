// Time: O(n log n)  Space: O(1)
// Brute Force: Sort descending using Arrays.sort; return element at index k-1.
import java.util.Arrays;
public class KthLargestElementInArrayBrute {
    public int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums);
        return nums[nums.length - k]; // k-th from the end = k-th largest
    }
    public static void main(String[] args) {
        KthLargestElementInArrayBrute sol = new KthLargestElementInArrayBrute();
        System.out.println(sol.findKthLargest(new int[]{3,2,1,5,6,4}, 2)); // 5
        System.out.println(sol.findKthLargest(new int[]{3,2,3,1,2,4,5,5,6}, 4)); // 4
    }
}
