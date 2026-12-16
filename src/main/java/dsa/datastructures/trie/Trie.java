package dsa.datastructures.trie;

import java.util.HashMap;
import java.util.Map;

public class Trie {

    private static class Node {
        Map<Character, Node> children = new HashMap<>();
        boolean isEndOfWord;
    }

    private final Node root;

    public Trie() {
        root = new Node();
    }

    public void insert(String word) {
        Node current = root;

        for (char c : word.toCharArray()) {
            current = current.children.computeIfAbsent(c, key -> new Node());
        }
        current.isEndOfWord = true;
    }

    public boolean search(String word) {
        Node node = findNode(word);
        return node != null && node.isEndOfWord;
    }

    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    private Node findNode(String word) {
        Node current = root;

        for (char c : word.toCharArray()) {
            current = current.children.get(c);
            if (current == null) {
                return null;
            }
        }
        return current;
    }

    public static void main(String[] args) {
        Trie trie = new Trie();

        trie.insert("apple");
        trie.insert("app");
        trie.insert("application");

        System.out.println("Search 'app': " + trie.search("app"));
        System.out.println("Search 'appl': " + trie.search("appl"));
        System.out.println("Starts with 'appl': " + trie.startsWith("appl"));
        System.out.println("Starts with 'banana': " + trie.startsWith("banana"));
    }
}
