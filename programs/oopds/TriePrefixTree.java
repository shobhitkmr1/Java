package oopds;

import java.util.HashMap;
import java.util.Map;

/**
 * Prefix tree (Trie) supporting O(L) word insertion, exact lookup, and prefix matching.
 */
public class TriePrefixTree {

    private static class TrieNode {
        final Map<Character, TrieNode> children = new HashMap<>();
        boolean isWord;
    }

    private final TrieNode root = new TrieNode();

    public void insert(String word) {
        if (word == null || word.isEmpty()) {
            return;
        }
        TrieNode cur = root;
        for (int i = 0; i < word.length(); i++) {
            cur = cur.children.computeIfAbsent(word.charAt(i), k -> new TrieNode());
        }
        cur.isWord = true;
    }

    public boolean search(String word) {
        TrieNode node = walk(word);
        return node != null && node.isWord;
    }

    public boolean startsWith(String prefix) {
        return walk(prefix) != null;
    }

    private TrieNode walk(String text) {
        if (text == null || text.isEmpty()) {
            return null;
        }
        TrieNode cur = root;
        for (int i = 0; i < text.length(); i++) {
            cur = cur.children.get(text.charAt(i));
            if (cur == null) {
                return null;
            }
        }
        return cur;
    }

    public static void main(String[] args) {
        TriePrefixTree trie = new TriePrefixTree();
        trie.insert("java");
        trie.insert("javascript");
        System.out.println("search(java)=" + trie.search("java")
                + ", search(jav)=" + trie.search("jav")
                + ", startsWith(jav)=" + trie.startsWith("jav"));
    }
}
