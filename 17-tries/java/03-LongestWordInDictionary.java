/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd build a trie and require every prefix along a candidate's path to end a word.
 * - Among qualifying words I'd keep the longest, then use lexicographic order to break ties.
 * Time complexity: O(S) for total input characters S, including candidate walks and tie
 *   comparisons.
 * Space complexity: O(S) auxiliary trie space.
 */

// 720. Longest Word in Dictionary
// https://leetcode.com/problems/longest-word-in-dictionary/
// Solution preserves words and uses iterative traversal. LeetCode currently labels this Medium.
import java.util.*;

class Solution {
    public String longestWord(String[] words) {

        Trie trie = new Trie();
        for(String word : words)
            trie.insert(word);

        String out = "";
        for(String word : words) {
            if (trie.modifiedSearch(word)) {
                if (word.length() > out.length())
                    out = word;
                if (word.length() == out.length())
                    out = (word.compareTo(out) < 0 ? word : out);
            }
        }
        return out;
    }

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
        
        public boolean modifiedSearch(String word) {
            TrieNode currNode = root;
            for(int i=0; i<word.length(); i++) {
                char ch = word.charAt(i);
                if (!currNode.children.containsKey(ch))
                    return false;
                if (!currNode.children.get(ch).isEnd)
                    return false;
                currNode = currNode.children.get(ch);
            }
            return currNode.isEnd;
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
}