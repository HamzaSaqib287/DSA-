// Time: O(n * L) insert/search  Space: O(n * L)
// Brute Force: Store all inserted words in a list; search/startsWith scan the list.
import java.util.ArrayList;
import java.util.List;

public class ImplementTrieBrute {
    private List<String> words = new ArrayList<>();
    public void insert(String word) { words.add(word); }
    public boolean search(String word) { return words.contains(word); }
    public boolean startsWith(String prefix) {
        for (String w : words) if (w.startsWith(prefix)) return true;
        return false;
    }
    public static void main(String[] args) {
        ImplementTrieBrute trie = new ImplementTrieBrute();
        trie.insert("apple");
        System.out.println(trie.search("apple"));   // true
        System.out.println(trie.search("app"));     // false
        System.out.println(trie.startsWith("app")); // true
        trie.insert("app");
        System.out.println(trie.search("app"));     // true
    }
}
