// Time: O(n*m)  Space: O(1)
// Brute Force: Compare all strings character by character column by column.
public class LongestCommonPrefixBrute {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        StringBuilder prefix = new StringBuilder();
        for (int c = 0; c < strs[0].length(); c++) {
            char ch = strs[0].charAt(c);
            for (int i = 1; i < strs.length; i++) {
                if (c >= strs[i].length() || strs[i].charAt(c) != ch) {
                    return prefix.toString();
                }
            }
            prefix.append(ch);
        }
        return prefix.toString();
    }
    public static void main(String[] args) {
        LongestCommonPrefixBrute sol = new LongestCommonPrefixBrute();
        System.out.println(sol.longestCommonPrefix(new String[]{"flower","flow","flight"})); // fl
        System.out.println(sol.longestCommonPrefix(new String[]{"dog","racecar","car"}));    // ""
    }
}
