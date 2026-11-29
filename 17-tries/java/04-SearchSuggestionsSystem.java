/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd insert sorted products into a trie and cache the first three suggestions at every
 *   prefix.
 * - Then a query follows one path, returning those cached lists for each typed character.
 * Time complexity: O(nL log(n + 1) + S + Q) for n products, maximum product length L, total
 *   product characters S, and query length Q.
 * Space complexity: O(S + n) auxiliary trie/sorted-copy storage, plus O(Q) output references.
 */

// 1268. Search Suggestions System
// https://leetcode.com/problems/search-suggestions-system/
// Solution keeps at most three suggestions per trie node and leaves products unchanged.
import java.util.*;

class Solution {

    public List<List<String>> suggestedProducts(String[] products, String searchWord) {

        Arrays.sort(products);

        Trie trie = new Trie();

        for (String product : products)
            trie.insert(product);

        return trie.search(searchWord);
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

                if (currNode.suggestions.size() < 3)
                    currNode.suggestions.add(word);
            }
            currNode.isEnd = true;
        }

        public List<List<String>> search(String word) {

            List<List<String>> out = new ArrayList<>();
            TrieNode currNode = root;

            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);

                if (currNode != null)
                    currNode = currNode.children.get(ch);

                if (currNode == null)
                    out.add(new ArrayList<>());
                else
                    out.add(currNode.suggestions);
            }

            return out;
        }

        class TrieNode {
            Map<Character, TrieNode> children;
            boolean isEnd;
            List<String> suggestions;

            TrieNode() {
                children = new HashMap<>();
                isEnd = false;
                suggestions = new ArrayList<>();
            }
        }
    }
}
