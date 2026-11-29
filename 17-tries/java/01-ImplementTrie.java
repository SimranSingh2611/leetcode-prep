/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd store one trie edge per lowercase character and mark complete word endings.
 * - Exact search requires a terminal marker, while prefix search succeeds as soon as the whole
 *   prefix path exists.
 * Time complexity: Each insert, search, or startsWith: O(L) for argument length L.
 * Space complexity: O(S) persistent trie space for total inserted characters S; O(1) traversal
 *   state per operation.
 */

// 208. Implement Trie (Prefix Tree)
// https://leetcode.com/problems/implement-trie-prefix-tree/
// NeetCode 150: https://neetcode.io/problems/implement-prefix-tree/question?list=neetcode150
// Trie is the required design class. The implementation assumes lowercase English letters.
import java.util.*;

class Trie {

    TrieNode root;

    public Trie() {
        root = new TrieNode();
    }
    
    public void insert(String word) {
        TrieNode currNode = root;
        for(int i=0; i<word.length(); i++) {
            char ch = word.charAt(i);
            if (!currNode.children.containsKey(ch))
                currNode.children.put(ch, new TrieNode());
            
            currNode = currNode.children.get(ch);
        }
        currNode.isEnd = true;
    }
    
    public boolean search(String word) {
        TrieNode currNode = root;
        for(int i=0; i<word.length(); i++) {
            char ch = word.charAt(i);
            if (!currNode.children.containsKey(ch))
                return false;
            
            currNode = currNode.children.get(ch);
        }
        return currNode.isEnd;
    }
    
    public boolean startsWith(String prefix) {
        TrieNode currentNode = root;
        for(int i=0; i<prefix.length(); i++) {
            char ch = prefix.charAt(i);
            if (!currentNode.children.containsKey(ch)) {
                return false;
            }
            currentNode = currentNode.children.get(ch);
        }
        return true;
    }

    class TrieNode {
        Map<Character, TrieNode> children;
        boolean isEnd;

        TrieNode() {
            children = new HashMap<>();
            isEnd = false;
        }
    }
}
