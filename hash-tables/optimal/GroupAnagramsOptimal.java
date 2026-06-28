// Time: O(n * k log k)  Space: O(n)
// Optimal: Use sorted word as HashMap key; all anagrams share the same key.
import java.util.*;
public class GroupAnagramsOptimal {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars); // canonical anagram key
            String key = new String(chars);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
    public static void main(String[] args) {
        GroupAnagramsOptimal sol = new GroupAnagramsOptimal();
        System.out.println(sol.groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"}));
    }
}
