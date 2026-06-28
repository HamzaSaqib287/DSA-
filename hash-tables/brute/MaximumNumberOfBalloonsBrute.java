// Time: O(n)  Space: O(1)
// Brute Force: Count occurrences of b,a,l,o,n manually; compute floor division.
public class MaximumNumberOfBalloonsBrute {
    public int maxNumberOfBalloons(String text) {
        int b=0,a=0,l=0,o=0,n=0;
        for (char c : text.toCharArray()) {
            if (c=='b') b++;
            else if (c=='a') a++;
            else if (c=='l') l++;
            else if (c=='o') o++;
            else if (c=='n') n++;
        }
        // "balloon" needs 1 b,1 a,2 l,2 o,1 n
        return Math.min(Math.min(Math.min(b, a), Math.min(l/2, o/2)), n);
    }
    public static void main(String[] args) {
        MaximumNumberOfBalloonsBrute sol = new MaximumNumberOfBalloonsBrute();
        System.out.println(sol.maxNumberOfBalloons("nlaebolko"));     // 1
        System.out.println(sol.maxNumberOfBalloons("loonbalxballoon")); // 2
    }
}
