// Time: O(n)  Space: O(n)
// Brute Force: Clean the string (keep alnum, lowercase), then compare to its reverse.
public class ValidPalindromeBrute {
    public boolean isPalindrome(String s) {
        StringBuilder clean = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) clean.append(Character.toLowerCase(c));
        }
        String forward = clean.toString();
        String backward = clean.reverse().toString();
        return forward.equals(backward);
    }
    public static void main(String[] args) {
        ValidPalindromeBrute sol = new ValidPalindromeBrute();
        System.out.println(sol.isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(sol.isPalindrome("race a car"));                     // false
    }
}
