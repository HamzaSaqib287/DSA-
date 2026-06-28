// Time: O(n log n)  Space: O(1)
// Optimal: Sort lexicographically; only compare first and last strings.
import java.util.Arrays;
public class LongestCommonPrefixOptimal {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        Arrays.sort(strs); // lexicographic sort
        String first = strs[0], last = strs[strs.length - 1];
        int i = 0;
        while (i < first.length() && i < last.length() && first.charAt(i) == last.charAt(i)) {
            i++;
        }
        return first.substring(0, i);
    }
    public static void main(String[] args) {
        LongestCommonPrefixOptimal sol = new LongestCommonPrefixOptimal();
        System.out.println(sol.longestCommonPrefix(new String[]{"flower","flow","flight"})); // fl
        System.out.println(sol.longestCommonPrefix(new String[]{"dog","racecar","car"}));    // ""
    }
}
