/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd compare the window length minus its most frequent character count with the replacement
 *   budget.
 * - A running maximum frequency supports the longest-length calculation even when that maximum
 *   becomes stale during shrinking.
 * Time complexity: O(n) for string length n.
 * Space complexity: O(1) for 26 uppercase-letter counters.
 */

// 424. Longest Repeating Character Replacement
// https://leetcode.com/problems/longest-repeating-character-replacement/
// NeetCode 150: https://neetcode.io/problems/longest-repeating-substring-with-replacement/question?list=neetcode150
// O(n) time and O(1) space for uppercase English letters.
class Solution {
    public int characterReplacement(String s, int k) {

        Map<Character, Integer> freqMap = new HashMap<>();

        int left = 0, right = 0;
        int maxLength = 0;
        int maxFreq = 0;

        while (right < s.length()) {

            // 1. Expand the window
            char rightChar = s.charAt(right);

            freqMap.put(rightChar, freqMap.getOrDefault(rightChar, 0) + 1);

            maxFreq = Math.max(maxFreq, freqMap.get(rightChar));

            // 2. Shrink until the window becomes valid
            while (right - left + 1 - maxFreq > k) {

                char leftChar = s.charAt(left);

                freqMap.put(leftChar, freqMap.get(leftChar) - 1);

                if (freqMap.get(leftChar) == 0)
                    freqMap.remove(leftChar);

                // Recalculate maximum frequency
                maxFreq = 0;

                for (int freq : freqMap.values()) {
                    maxFreq = Math.max(maxFreq, freq);
                }

                left++;
            }

            // 3. Calculate the answer
            maxLength = Math.max(maxLength, right - left + 1);

            right++;
        }

        return maxLength;
    }
}

