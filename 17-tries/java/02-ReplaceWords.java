/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd insert dictionary roots into a trie and follow each sentence word from its first
 *   letter.
 * - The first terminal encountered is its shortest replacement; a missing edge leaves the
 *   original word unchanged.
 * Time complexity: O(D + T) for dictionary character count D and sentence length T.
 * Space complexity: O(D) auxiliary trie and O(T) sentence-split/output storage.
 */

// 648. Replace Words
// https://leetcode.com/problems/replace-words/
// Solution assumes the problem's lowercase words and single-space sentence formatting; dictionary
// is unchanged.
import java.util.*;

class Solution {

    public String replaceWords(List<String> dictionary, String sentence) {

        Trie trie = new Trie();
        for (String word : dictionary)
            trie.insert(word);

        String[] words = sentence.split(" ");
        for (int i = 0; i < words.length; i++) {
            words[i] = trie.search(words[i]);
        }

        return String.join(" ", words);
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

        public String search(String word) {
            TrieNode currNode = root;
            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);
                if (!currNode.children.containsKey(ch))
                    return word;

                currNode = currNode.children.get(ch);

                if (currNode.isEnd)
                    return word.substring(0, i + 1);
            }
            return word;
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