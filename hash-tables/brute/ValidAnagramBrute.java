// Time: O(n log n)  Space: O(n)
// Brute Force: Sort both strings; if equal they are anagrams.
import java.util.Arrays;
public class ValidAnagramBrute {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        char[] sc = s.toCharArray(), tc = t.toCharArray();
        Arrays.sort(sc);
        Arrays.sort(tc);
        return Arrays.equals(sc, tc);
    }
    public static void main(String[] args) {
        ValidAnagramBrute sol = new ValidAnagramBrute();
        System.out.println(sol.isAnagram("anagram", "nagaram")); // true
        System.out.println(sol.isAnagram("rat", "car"));         // false
    }
}
