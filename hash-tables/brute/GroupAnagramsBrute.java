// Time: O(n^2 * k)  Space: O(n)
// Brute Force: For each word, find its group by comparing sorted chars with already-seen words.
import java.util.*;
public class GroupAnagramsBrute {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        boolean[] visited = new boolean[strs.length];
        for (int i = 0; i < strs.length; i++) {
            if (visited[i]) continue;
            List<String> group = new ArrayList<>();
            group.add(strs[i]);
            char[] si = strs[i].toCharArray(); Arrays.sort(si);
            for (int j = i + 1; j < strs.length; j++) {
                if (visited[j]) continue;
                char[] sj = strs[j].toCharArray(); Arrays.sort(sj);
                if (Arrays.equals(si, sj)) { group.add(strs[j]); visited[j] = true; }
            }
            result.add(group);
        }
        return result;
    }
    public static void main(String[] args) {
        GroupAnagramsBrute sol = new GroupAnagramsBrute();
        System.out.println(sol.groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"}));
    }
}
