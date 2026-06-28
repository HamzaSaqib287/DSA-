// Time: O(n)  Space: O(n)
// Optimal: HashSet for O(1) lookups; stop as soon as a duplicate is found.
import java.util.HashSet;
public class ContainsDuplicateOptimal {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        for (int n : nums) {
            if (!seen.add(n)) return true; // add returns false if already present
        }
        return false;
    }
    public static void main(String[] args) {
        ContainsDuplicateOptimal sol = new ContainsDuplicateOptimal();
        System.out.println(sol.containsDuplicate(new int[]{1,2,3,1})); // true
        System.out.println(sol.containsDuplicate(new int[]{1,2,3,4})); // false
    }
}
