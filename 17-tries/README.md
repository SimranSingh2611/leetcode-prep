# 17 — Tries

A trie shares work across strings with common prefixes. Start with the basic data structure, then practice prefix lookups, autocomplete, and wildcard matching.

## How to recognize this pattern

**Keywords / hints:** “prefix,” “autocomplete,” “dictionary,” “starts with,” “wildcard word search,” or many queries against a fixed word set.

**Structural test:** Can character-by-character traversal share work across many keys or prune whole groups of strings? What information must each prefix node store?

**Invariant / mental model:** A node represents exactly one prefix. Its children extend that prefix by one symbol, and terminal markers distinguish complete words from mere prefixes.

**When not to use it:** For exact whole-key membership alone, a hash set is usually simpler. One prefix query over a tiny list may not justify building a trie. Fixed child arrays trade memory for simple lookup.

**Prerequisites:** Hash maps and sets (01), recursion (11), and backtracking (14) for wildcard searches.

Keywords suggest a candidate technique; the structural test and constraints decide whether it actually works.

## Practice progression

Solve in numbered order. All five exercises are Medium.

[Java solution index](./java/README.md) · [Full roadmap](../README.md) · [Recognition guide](../PATTERN_RECOGNITION.md)

## 1. [Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) — Medium

**NeetCode 150:** [Practice problem](https://neetcode.io/problems/implement-prefix-tree/question?list=neetcode150)

**Source:** Blind 75 + NeetCode 150 · **Practice role:** Core list selection

**Recognize it:** Support repeated insertion, exact-word lookup, and prefix lookup over the same dictionary.

**Talking points:**

- I'd store one trie edge per lowercase character and mark complete word endings.
- Exact search requires a terminal marker, while prefix search succeeds as soon as the whole
  prefix path exists.

**Solution:** Walk one edge per lowercase character, creating missing nodes during insert. Mark the last node as a word ending. search requires both a successful walk and a terminal marker; startsWith requires only a successful walk.

**Complexity:**

**Time complexity:** Each `insert`, `search`, or `startsWith`: `O(L)` for argument length `L`.

**Space complexity:** `O(S)` persistent trie space for total inserted characters `S`; `O(1)`
traversal state per operation.

**Java:** [ImplementTrie](./java/01-ImplementTrie.java) — Trie is the required design class. The implementation assumes lowercase English letters.

**Potential interviewer follow-ups:**

- Why is a terminal flag necessary? A prefix such as app may exist on the path for apple without being an inserted word.
- How would you delete a word? Clear its terminal flag and prune nodes only when they have neither children nor a remaining word ending; counts help with duplicate insertions.

## 2. [Replace Words](https://leetcode.com/problems/replace-words/) — Medium

**Source:** Supplemental · **Practice role:** Additional pattern practice

**Recognize it:** For each sentence word, find the shortest dictionary word that is its prefix.

**Talking points:**

- I'd insert dictionary roots into a trie and follow each sentence word from its first letter.
- The first terminal encountered is its shortest replacement; a missing edge leaves the original
  word unchanged.

**Solution:** Insert roots into a trie. Walk each sentence word until a terminal node is reached; that earliest terminal is the shortest replacement. If an edge is missing, retain the original word.

**Complexity:**

**Time complexity:** `O(D + T)` for dictionary character count `D` and sentence length `T`.

**Space complexity:** `O(D)` auxiliary trie and `O(T)` sentence-split/output storage.

**Java:** [ReplaceWords](./java/02-ReplaceWords.java) — Solution assumes the problem's lowercase words and single-space sentence formatting; dictionary is unchanged.

**Potential interviewer follow-ups:**

- What if the longest matching root is wanted? Continue walking while remembering the last terminal node.
- Why is searching roots one by one wasteful? Repeated roots share prefix comparisons, which the trie performs just once per sentence word.

## 3. [Longest Word in Dictionary](https://leetcode.com/problems/longest-word-in-dictionary/) — Medium

**Source:** Supplemental · **Practice role:** Additional pattern practice

**Recognize it:** A word is buildable only if every nonempty prefix is also a complete dictionary word.

**Talking points:**

- I'd build a trie and require every prefix along a candidate's path to end a word.
- Among qualifying words I'd keep the longest, then use lexicographic order to break ties.

**Solution:** Build a trie containing all words, then walk each candidate and require a terminal marker at every step. Among valid candidates choose the longest, breaking ties lexicographically. This tests a chain of word endings, not just whether a prefix path exists.

**Complexity:**

**Time complexity:** `O(S)` for total input characters `S`, including candidate walks and tie
comparisons.

**Space complexity:** `O(S)` auxiliary trie space.

**Java:** [LongestWordInDictionary](./java/03-LongestWordInDictionary.java) — Solution preserves words and uses iterative traversal. LeetCode currently labels this Medium.

**Potential interviewer follow-ups:**

- Why isn't the deepest trie node always the answer? Intermediate prefixes may not be complete words.
- Could a hash set solve it? Yes; sorting by length and accepting a word when its one-character-shorter prefix is accepted is an alternative.

## 4. [Search Suggestions System](https://leetcode.com/problems/search-suggestions-system/) — Medium

**Source:** Supplemental · **Practice role:** Additional pattern practice

**Recognize it:** After every typed prefix, return the three lexicographically smallest matching dictionary words.

**Talking points:**

- I'd insert sorted products into a trie and cache the first three suggestions at every prefix.
- Then a query follows one path, returning those cached lists for each typed character.

**Solution:** Sort a copy of the products. Insert them in that order, retaining only the first three product references at each prefix node. Querying then follows the search word once and copies each node's precomputed suggestions; missing prefixes yield empty lists thereafter.

**Complexity:**

**Time complexity:** `O(nL log(n + 1) + S + Q)` for `n` products, maximum product length `L`,
total product characters `S`, and query length `Q`.

**Space complexity:** `O(S + n)` auxiliary trie/sorted-copy storage, plus `O(Q)` output
references.

**Java:** [SearchSuggestionsSystem](./java/04-SearchSuggestionsSystem.java) — Solution keeps at most three suggestions per trie node and leaves products unchanged.

**Potential interviewer follow-ups:**

- Can sorting plus binary search replace the trie? Yes; each prefix identifies a contiguous range in lexicographic order.
- How would deletions affect cached top-three lists? Removing one cached product requires finding a replacement, so richer per-prefix metadata or rebuilding may be needed.

## 5. [Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) — Medium

**NeetCode 150:** [Practice problem](https://neetcode.io/problems/design-word-search-data-structure/question?list=neetcode150)

**Source:** Blind 75 + NeetCode 150 · **Practice role:** Core list selection

**Recognize it:** Dictionary membership with '.' matching any single character; only wildcard positions branch.

**Talking points:**

- I'd insert words normally, but let a dot in a search branch over every existing child.
- A match must end at a terminal node, so matching a prefix of a longer word is insufficient.

**Solution:** Insert words normally. Search follows one edge for a letter, or recursively tries every existing child for a dot. A match requires reaching the end of the pattern at a terminal node, so a longer word cannot satisfy a shorter pattern.

**Complexity:**

**Time complexity:** `addWord`: `O(L)`; `search`: `O(V)` visited-node work, loosely bounded by
`O(L 26^d)` for `d` dots in a length-`L` pattern.

**Space complexity:** `O(S)` persistent trie storage and `O(L)` recursive search stack.

**Java:** [DesignAddAndSearchWordsDataStructure](./java/05-DesignAddAndSearchWordsDataStructure.java) — WordDictionary is the required design class; '.' matches exactly one character.

**Potential interviewer follow-ups:**

- Why isn't wildcard search always O(L)? Each dot may branch to many child paths.
- What if '*' matches any number of characters? The state becomes (trie node, pattern index) with skip/repeat transitions; memoization may be needed to avoid repeated states.
