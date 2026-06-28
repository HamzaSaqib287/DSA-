// Time: O(n)  Space: O(1)
// Optimal: Use a frequency array for all 26 chars; index by char - 'a'.
public class MaximumNumberOfBalloonsOptimal {
    public int maxNumberOfBalloons(String text) {
        int[] freq = new int[26];
        for (char c : text.toCharArray()) freq[c - 'a']++;
        // "balloon" = b(1) a(1) l(2) o(2) n(1)
        return Math.min(Math.min(Math.min(freq['b'-'a'], freq['a'-'a']),
                        Math.min(freq['l'-'a'] / 2, freq['o'-'a'] / 2)),
                        freq['n'-'a']);
    }
    public static void main(String[] args) {
        MaximumNumberOfBalloonsOptimal sol = new MaximumNumberOfBalloonsOptimal();
        System.out.println(sol.maxNumberOfBalloons("nlaebolko"));     // 1
        System.out.println(sol.maxNumberOfBalloons("loonbalxballoon")); // 2
    }
}
