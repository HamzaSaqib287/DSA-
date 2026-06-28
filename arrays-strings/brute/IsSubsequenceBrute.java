// Time: O(n*m)  Space: O(1)
// Brute Force: For each char in s, scan t from the beginning — nested loops.
public class IsSubsequenceBrute {
    public boolean isSubsequence(String s, String t) {
        int si = 0;
        for (int ti = 0; ti < t.length() && si < s.length(); ti++) {
            if (s.charAt(si) == t.charAt(ti)) si++;
        }
        return si == s.length();
    }
    public static void main(String[] args) {
        IsSubsequenceBrute sol = new IsSubsequenceBrute();
        System.out.println(sol.isSubsequence("ace", "abcde")); // true
        System.out.println(sol.isSubsequence("aec", "abcde")); // false
    }
}
