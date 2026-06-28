// Time: O(n+m)  Space: O(1)
// Optimal: Two pointers advance independently through s and t in a single pass.
public class IsSubsequenceOptimal {
    public boolean isSubsequence(String s, String t) {
        int si = 0, ti = 0;
        while (si < s.length() && ti < t.length()) {
            if (s.charAt(si) == t.charAt(ti)) si++; // match: advance both
            ti++;                                    // always advance t
        }
        return si == s.length();
    }
    public static void main(String[] args) {
        IsSubsequenceOptimal sol = new IsSubsequenceOptimal();
        System.out.println(sol.isSubsequence("ace", "abcde")); // true
        System.out.println(sol.isSubsequence("aec", "abcde")); // false
    }
}
