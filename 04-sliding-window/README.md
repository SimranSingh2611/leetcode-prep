# 04 — Sliding Window

A sliding window represents a contiguous range and maintains just enough state
to add the new right endpoint and remove the old left endpoint. Start with fixed
windows, then learn variable windows whose validity changes monotonically, and
finally add frequency maps or monotonic deques.

## How to recognize this pattern

**Keywords / hints:** “longest/shortest contiguous substring or subarray,” “at most k,” “no repeats,” “fixed length k,” or a constraint maintained by adding/removing endpoints.

**Structural test:** Can window state be updated incrementally, and can validity be restored by moving the left boundary forward only? For variable windows, prove the relevant monotonicity rather than relying on the word “subarray.”

**Invariant / mental model:** The state describes the current contiguous window. Longest-valid problems usually shrink while invalid, then record; shortest-valid problems usually record and shrink while valid. Fixed-size windows remove the element that leaves.

**When not to use it:** Negative values break the usual sum-based expand/shrink monotonicity, though they do not invalidate every kind of window problem. Use prefix-state techniques for exact sums with negatives. Noncontiguous subsequences are not windows.

**Prerequisites:** 03 two pointers, 01 frequency maps, 02 prefix sums as a contrast. Sliding Window Maximum adds a monotonic deque; revisit after 09.

Keywords are clues, not guarantees. Prove the structural condition before choosing a template.

[All-pattern recognition guide](../PATTERN_RECOGNITION.md) · [Full roadmap](../README.md)

**Difficulty mix:** 3 Easy / 11 Medium / 2 Hard

**Java implementations:** [Open the solution index](./java/README.md)

The source-based practice set draws from both study sheets. [NeetCode 250](https://neetcode.io/practice/practice/neetcode250) · [Striver's 180 pattern sheet](https://takeuforward.org/prep-hub/strivers-180-master-dsa-patterns?open=2227%2C2228%2C2229)

Two exercises in that set have Java solutions in other chapters.

- LC 121 tracks the best buy price as the sell day advances. [Best Time to Buy and Sell Stock](../07-kadanes-algorithm/java/01-BestTimeToBuyAndSellStock.java)
- LC 930 can count exact sums by subtracting two at-most window counts. The existing Java solution uses prefix sums. [Binary Subarrays With Sum](../02a-prefix-sum-with-hashmap/java/03-BinarySubarraysWithSum.java)

## 1. [Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) — Easy

**Source:** Supplemental

**Talking points:**

- I'd compute the first length-`k` sum and slide by adding the entering value and subtracting
  the leaving one.
- All windows have the same size, so maximizing their sum also maximizes their average.

**Solution:** Sum the first `k` elements. For every later index, add the entering
value and subtract the value leaving at `i - k`, then update the largest sum.
Divide by `k` only once at the end; maximizing the sum and average is equivalent
because every candidate has the same length.

**Complexity:**

**Time complexity:** `O(n)` for `n` values.

**Space complexity:** `O(1)` auxiliary space.

**Potential interviewer follow-ups:**

- How would you return the window's starting index as well as its average?
- What changes if the window may have any length of at least `k`?

## 2. [Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/) — Easy

**Source:** NeetCode 250 · [Practice problem](https://neetcode.io/problems/contains-duplicate-ii/question?list=neetcode250)

**Talking points:**

- I'd keep a set of values from the allowed index-distance window.
- Before checking the next value, I'd expire anything too far behind; a match then satisfies
  both duplication and distance.

**Solution:** Maintain a set containing at most the previous `k` values. Before
adding `nums[right]`, remove the element that has just fallen more than `k`
indices behind; membership now answers whether the same value occurs within the
allowed distance. A last-seen-index map is an equally direct alternative.

**Complexity:**

**Time complexity:** `O(n)` expected for `n` values.

**Space complexity:** `O(min(n, k + 1))` auxiliary space, including the current value during
insertion.

**Potential interviewer follow-ups:**

- Solve it with a map of last-seen indices.
- How would you also enforce that the two values differ by at most `t`?

## 3. [Defuse the Bomb](https://leetcode.com/problems/defuse-the-bomb/) — Easy

**Source:** Supplemental

**Talking points:**

- I'd maintain the sum of the next or previous `abs(k)` elements, depending on the sign.
- Modulo indexing slides that window around the circle; `k = 0` produces zeros.

**Solution:** Treat the array as circular, choose the initial `|k|`-element
window on the correct side of each index, and slide it using modulo indexing.
For positive `k` the window contains following elements; for negative `k` it
contains preceding elements; for zero every answer is zero.

**Complexity:**

**Time complexity:** `O(n)` under the guarantee `abs(k) < n`.

**Space complexity:** `O(1)` auxiliary state, plus `O(n)` output.

**Potential interviewer follow-ups:**

- Eliminate modulo operations by temporarily viewing the input as doubled.
- What if `|k|` can be larger than the array length?

## 4. [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) — Medium

**NeetCode 150:** [Practice problem](https://neetcode.io/problems/longest-substring-without-duplicates/question?list=neetcode150)

**Source:** Blind 75 + NeetCode 150

**Talking points:**

- I'd store each character's latest index while expanding the right edge.
- A repeat inside the window moves the left edge just beyond its previous occurrence, and the
  left edge never moves backward.

**Solution:** Expand the right edge and track the latest index of every character.
On a repeat inside the current window, jump `left` to one position after that
earlier occurrence, using `max` so `left` never moves backward. Every window
after adjustment contains unique characters.

**Complexity:**

**Time complexity:** `O(n)` for string length `n`.

**Space complexity:** `O(1)` for the primary 128-entry ASCII array; a generalized map uses
`O(A)` for `A` distinct characters.

**Potential interviewer follow-ups:**

- Return the substring itself, with a deterministic tie-breaking rule.
- Find the longest substring in which every character appears at most twice.

## 5. [Longest Substring with At Most K Distinct Characters](https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/) — Medium

**Source:** Striver 180 · **Practice role** Variable-size frequency window · **Access:** LeetCode Premium

**Recognize it** when validity depends on how many different characters are present. This uses the same rule as Fruit Into Baskets with a configurable limit.

**Talking points**

- The keys of the frequency map represent the distinct characters in the window.
- Remove a key when its frequency reaches zero so the map size stays accurate during shrinking.

**Solution**

Increment the count for each entering character. While the map has more than `k` keys, decrement the count of the character at `left`, remove its key if the count reaches zero, and advance `left`. Record the longest valid length after shrinking.

**Complexity**

**Time complexity** is `O(n)` expected for a string of length `n`. **Space complexity** is `O(min(n, k + 1))` for the map, including a newly added character before shrinking.

**Java** [05-LongestSubstringWithAtMostKDistinctCharacters.java](./java/05-LongestSubstringWithAtMostKDistinctCharacters.java)

TakeUForward's starter calls the method `kDistinctChar`. [TakeUForward problem statement](https://takeuforward.org/practice/dsa/longest-substring-with-at-most-k-distinct-characters)

**Potential interviewer follow-ups**

- How would you return the earliest longest substring when several tie?
- How would you count substrings with exactly `k` distinct characters?

## 6. [Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) — Medium

**NeetCode 150:** [Practice problem](https://neetcode.io/problems/longest-repeating-substring-with-replacement/question?list=neetcode150)

**Source:** Blind 75 + NeetCode 150

**Talking points:**

- I'd compare the window length minus its most frequent character count with the replacement
  budget.
- A running maximum frequency supports the longest-length calculation even when that maximum
  becomes stale during shrinking.

**Solution:** Track frequencies in the window and the highest frequency seen.
The window is feasible when `windowLength - maxFrequency <= k`; otherwise move
the left edge and decrement its character. The recorded maximum frequency may
be stale, but it never causes the best answer to shrink and remains sufficient
for finding the maximum length.

**Complexity:**

**Time complexity:** `O(n)` for string length `n`.

**Space complexity:** `O(1)` for 26 uppercase-letter counters.

**Potential interviewer follow-ups:**

- Why is it safe not to decrease `maxFrequency` when the left edge moves?
- Return the replacement character and the actual window.

## 7. [Permutation in String](https://leetcode.com/problems/permutation-in-string/) — Medium

**NeetCode 150:** [Practice problem](https://neetcode.io/problems/permutation-string/question?list=neetcode150)

**Source:** NeetCode 150

**Talking points:**

- A permutation must occupy a window exactly as long as the first string.
- I'd slide that fixed window over the second string and compare its 26-letter counts with the
  required counts.

**Solution:** A permutation must occupy a window exactly as long as the pattern.
Maintain character counts for that fixed-size window and compare them with the
pattern counts after each slide. An optimized version tracks how many alphabet
positions currently have equal counts, making each comparison constant time.

**Complexity:**

**Time complexity:** `O(n + m)` for the two string lengths.

**Space complexity:** `O(1)` for fixed lowercase-letter counters.

**Potential interviewer follow-ups:**

- Return every starting index of an anagram rather than a boolean.
- Support a large Unicode alphabet without comparing whole maps each time.

## 8. [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) — Medium

**Source:** NeetCode 250 · [Practice problem](https://neetcode.io/problems/minimum-size-subarray-sum/question?list=neetcode250)

**Talking points:**

- Positive values make the window sum monotonic as either boundary moves.
- I'd expand until the target is met, then shrink repeatedly while recording the shortest valid
  window.

**Solution:** Because all values are positive, expanding right can only increase
the sum and removing from the left can only decrease it. Add each right value,
then shrink from the left while the target is still met, recording the shortest
valid length before each removal.

**Complexity:**

**Time complexity:** `O(n)` amortized overall; each pointer advances at most `n` times.

**Space complexity:** `O(1)` auxiliary space.

**Potential interviewer follow-ups:**

- Why does this window fail if negative numbers are permitted?
- Solve the positive-number version with prefix sums and binary search.

## 9. [Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/) — Medium

**Source:** Supplemental

**Talking points:**

- I'd frame this as the longest window with at most two distinct fruit types.
- When a third type appears, I'd shrink and update counts until the window is valid again.

**Solution:** This is the longest subarray containing at most two distinct values.
Expand right while counting fruit types; whenever more than two types are present,
decrement and possibly remove the leftmost type until the window is valid again.
Update the best length for each valid window.

**Complexity:**

**Time complexity:** `O(n)` expected for `n` fruits.

**Space complexity:** `O(1)` auxiliary space; at most three types are tracked during adjustment.

**Potential interviewer follow-ups:**

- Generalize the implementation to at most `k` distinct values.
- How would you compute the number of subarrays with exactly two distinct values?

## 10. [Maximum Points You Can Obtain from Cards](https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/) — Medium

**Source:** Striver 180 · **Practice role** Fixed-size complement window · **Access:** Free problem

**Recognize it** when taking exactly `k` items from either end leaves one contiguous block of known length.

**Talking points**

- The cards left behind always form a block of length `n - k`. Every block of that length corresponds to a valid choice from the ends.
- The total score is fixed, so the best choice leaves the block with the smallest sum.

**Solution**

Sum all the cards, then slide a window of length `n - k` across the array. Add the entering card and subtract the leaving one on each step. Subtract the minimum window sum from the total. When `k` equals `n`, taking all the cards gives the total directly.

**Complexity**

**Time complexity** is `O(n)` for `n` cards. **Space complexity** is `O(1)` auxiliary space.

**Java** [10-MaximumPointsYouCanObtainFromCards.java](./java/10-MaximumPointsYouCanObtainFromCards.java)

**Potential interviewer follow-ups**

- How would you compare the `k + 1` ways to split the draws between the ends in `O(k)` time?
- How would you return the number of cards taken from each end along with the score?

## 11. [Find K Closest Elements](https://leetcode.com/problems/find-k-closest-elements/) — Medium

**Source:** NeetCode 250 · **Practice role** Sorted endpoint trimming · **Access:** Free problem

**Recognize it** when the input is sorted and the best `k` values can be returned as a contiguous block.

**Talking points**

- A value between the two endpoints is at most as far from `x` as the farther endpoint.
- Discard the right endpoint on a tie to favor smaller values. The surviving block stays sorted.

**Solution**

Start with the full range. While it contains more than `k` elements, compare the two endpoint distances and remove the farther one. Cast to `long` before subtracting to keep the comparison safe for any `int` values. Copy the remaining `k` elements into the result.

**Complexity**

**Time complexity** is `O(n - k)` for trimming and `O(k)` to return the elements, or `O(n)` overall. **Space complexity** is `O(1)` auxiliary space plus `O(k)` for the result.

**Java** [11-FindKClosestElements.java](./java/11-FindKClosestElements.java) · [NeetCode 250 practice](https://neetcode.io/problems/find-k-closest-elements/question?list=neetcode250)

**Potential interviewer follow-ups**

- How would you binary-search the left edge of the length-`k` result window?
- Which approach would you use if the input were unsorted?

## 12. [Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/) — Medium

**Source:** Striver 180 · **Practice role** Variable-size window with a flip budget · **Access:** Free problem

**Recognize it** when the question asks for the longest contiguous range with at most `k` elements that need changing.

**Talking points**

- The number of zeros in a window is exactly the number of flips it needs.
- After adding the right endpoint, move the left endpoint until the window fits the budget.

**Solution**

Expand the window and count zeros. Whenever the count exceeds `k`, advance `left` and decrement the count for each zero that leaves. The remaining window is the longest valid one ending at `right`. Update the maximum length at each step.

**Complexity**

**Time complexity** is `O(n)` for `n` elements since both endpoints move forward at most `n` times. **Space complexity** is `O(1)` auxiliary space.

**Java** [12-MaxConsecutiveOnesIII.java](./java/12-MaxConsecutiveOnesIII.java)

**Potential interviewer follow-ups**

- How would you return the best range and the positions to flip?
- What window state would you track if each zero had its own nonnegative flip cost?

## 13. [Number of Substrings Containing All Three Characters](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/) — Medium

**Source:** Striver 180 · **Practice role** Counting windows with required coverage · **Access:** Free problem

**Recognize it** when every valid substring remains valid if you extend it to the left.

**Talking points**

- For each right endpoint, shrink until the window first lacks one of `a`, `b`, or `c`.
- Every earlier start still includes all three characters, so add `left` to the count.

**Solution**

Keep three character counts. After adding the right character, remove left characters while all three counts are positive. At that point `left` is the first invalid start for this right endpoint. Starts in `[0, left)` are all valid, including starts that were already valid at previous right endpoints.

**Complexity**

**Time complexity** is `O(n)` for a string of length `n`. **Space complexity** is `O(1)` for three counters.

**Java** [13-NumberOfSubstringsContainingAllThreeCharacters.java](./java/13-NumberOfSubstringsContainingAllThreeCharacters.java)

**Potential interviewer follow-ups**

- How would you compute the number of valid starts from the three last-seen indices?
- How would you handle a requirement such as two `a`s, one `b`, and one `c`?

## 14. [Count Number of Nice Subarrays](https://leetcode.com/problems/count-number-of-nice-subarrays/) — Medium

**Source:** Striver 180 · **Practice role** Exact counts from at-most windows · **Access:** Free problem

**Recognize it** when the question asks for exactly `k` events and a window with at most `k` events can be maintained by moving its left boundary forward.

**Talking points**

- Subtract the count for at most `k - 1` odd values from the count for at most `k`.
- For each right endpoint, add `right - left + 1` once the window is within the odd-number budget.

**Solution**

In each at-most pass, expand right and count odd numbers. Shrink until the odd count is within the budget. Each start from `left` to `right` then gives a valid subarray ending at `right`. Subtract the two totals to keep the subarrays with exactly `k` odd values.

**Complexity**

**Time complexity** is `O(n)` across the two passes over `n` elements. **Space complexity** is `O(1)` auxiliary space.

**Java** [14-CountNumberOfNiceSubarrays.java](./java/14-CountNumberOfNiceSubarrays.java)

**Potential interviewer follow-ups**

- How would you count the same subarrays using a map of prefix odd counts?
- How would you find the longest subarray with exactly `k` odd numbers?

## 15. [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) — Hard

**NeetCode 150:** [Practice problem](https://neetcode.io/problems/minimum-window-with-characters/question?list=neetcode150)

**Source:** Blind 75 + NeetCode 150

**Talking points:**

- I'd count the required characters, expand until they are all covered, then shrink to the
  smallest valid window.
- When shrinking removes a required occurrence, I'd resume expansion; storing only the best
  endpoints delays output copying.

**Solution:** Count required characters and track how many required character
types currently meet their target. Expand right until all requirements are met,
then repeatedly shrink left while preserving validity, updating the best range.
When removing a needed character drops it below its target, the window becomes
invalid and expansion resumes.

**Complexity:**

**Time complexity:** `O(n + m)` for source length `n` and target length `m`.

**Space complexity:** `O(1)` ASCII counter state for the primary solution, plus up to `O(n)`
returned substring storage; a generalized map uses `O(A)` counters.

**Potential interviewer follow-ups:**

- Return all minimum windows if several have the same length.
- Adapt the requirement from a multiset of characters to a sequence that must appear in order.

## 16. [Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) — Hard

**NeetCode 150:** [Practice problem](https://neetcode.io/problems/sliding-window-maximum/question?list=neetcode150)

**Source:** NeetCode 150

**Talking points:**

- I'd keep candidate indices in a deque with decreasing values.
- Expired indices leave the front and dominated values leave the back, so the front is always
  the current maximum.

**Solution:** Keep indices in a deque with values in decreasing order. Remove
indices that leave the window from the front and remove smaller or equal values
from the back before appending the new index, since they can never become a
future maximum. The front is then the maximum for every complete window.

**Complexity:**

**Time complexity:** `O(n)` amortized overall.

**Space complexity:** `O(k)` auxiliary deque space, plus `O(n - k + 1)` output.

**Potential interviewer follow-ups:**

- Why are smaller values behind a newer, larger value permanently dominated?
- How would you maintain both the minimum and maximum of each window?
