// Time: O(n)  Space: O(1)
// Optimal: Two pointers from both ends; skip non-alphanumeric chars in-place.
public class ValidPalindromeOptimal {
    public boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left)))  left++;
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right)))
                return false;
            left++; right--;
        }
        return true;
    }
    public static void main(String[] args) {
        ValidPalindromeOptimal sol = new ValidPalindromeOptimal();
        System.out.println(sol.isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(sol.isPalindrome("race a car"));                     // false
    }
}
