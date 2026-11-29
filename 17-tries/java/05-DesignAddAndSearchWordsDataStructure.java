/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd insert words normally, but let a dot in a search branch over every existing child.
 * - A match must end at a terminal node, so matching a prefix of a longer word is insufficient.
 * Time complexity: addWord: O(L); search: O(V) visited-node work, loosely bounded by O(L 26^d)
 *   for d dots in a length-L pattern.
 * Space complexity: O(S) persistent trie storage and O(L) recursive search stack.
 */

// 211. Design Add and Search Words Data Structure
// https://leetcode.com/problems/design-add-and-search-words-data-structure/
// NeetCode 150: https://neetcode.io/problems/design-word-search-data-structure/question?list=neetcode150
// WordDictionary is the required design class; '.' matches exactly one character.
import java.util.*;

class WordDictionary {

    Trie trie;

    public WordDictionary() {
        trie = new Trie();
    }

    public void addWord(String word) {
        trie.insert(word);
    }

    public boolean search(String word) {
        return trie.search(word);
    }

    class Trie {

        TrieNode root;

        public Trie() {
            root = new TrieNode();
        }

        public void insert(String word) {
            TrieNode currNode = root;

            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);

                if (!currNode.children.containsKey(ch))
                    currNode.children.put(ch, new TrieNode());

                currNode = currNode.children.get(ch);
            }

            currNode.isEnd = true;
        }

        public boolean search(String word) {
            return dfs(word, 0, root);
        }

        private boolean dfs(String word, int index, TrieNode currNode) {

            if (index == word.length())
                return currNode.isEnd;

            char ch = word.charAt(index);

            if (ch == '.') {
                // Since . can match any character, we need to explore all possible branches until we find a match.
                // This is where DFS (Depth First Search) and backtracking come into the picture.
                for (TrieNode child : currNode.children.values()) {
                    if (dfs(word, index + 1, child))
                        return true;
                }
                return false;
            } else {
                if (!currNode.children.containsKey(ch))
                    return false;
                return dfs(word, index + 1, currNode.children.get(ch));
            }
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
