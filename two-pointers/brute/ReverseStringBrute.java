// Time: O(n)  Space: O(n)
// Brute Force: Copy chars into extra array in reverse order, then write back.
public class ReverseStringBrute {
    public void reverseString(char[] s) {
        char[] temp = new char[s.length];
        for (int i = 0; i < s.length; i++) temp[i] = s[s.length - 1 - i];
        for (int i = 0; i < s.length; i++) s[i] = temp[i];
    }
    public static void main(String[] args) {
        char[] s = {'h','e','l','l','o'};
        new ReverseStringBrute().reverseString(s);
        System.out.println(new String(s)); // olleh
    }
}
