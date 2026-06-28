// Time: O(n)  Space: O(1)
// Optimal: Two pointers swap from both ends toward the center — no extra space.
public class ReverseStringOptimal {
    public void reverseString(char[] s) {
        int left = 0, right = s.length - 1;
        while (left < right) {
            char tmp = s[left];
            s[left++] = s[right];
            s[right--] = tmp;
        }
    }
    public static void main(String[] args) {
        char[] s = {'h','e','l','l','o'};
        new ReverseStringOptimal().reverseString(s);
        System.out.println(new String(s)); // olleh
    }
}
