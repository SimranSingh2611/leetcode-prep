/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - Keep one frequency entry per distinct character in the current window.
 * - Remove the key when its last occurrence leaves so the map size stays accurate.
 * Time complexity: O(n) expected for a string of length n.
 * Space complexity: O(min(n, k + 1)) auxiliary space for the frequency map.
 */

// 340. Longest Substring with At Most K Distinct Characters
// https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/
// TakeUForward: https://takeuforward.org/practice/dsa/longest-substring-with-at-most-k-distinct-characters
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int lengthOfLongestSubstringKDistinct(String s, int k) {
        if (k <= 0)
            return 0;

        Map<Character, Integer> freqMap = new HashMap<>();

        int left = 0, right = 0;
        int maxLength = 0;

        while (right < s.length()) {

            // 1. Expand the window
            char rightChar = s.charAt(right);
            freqMap.put(rightChar, freqMap.getOrDefault(rightChar, 0) + 1);

            // 2. Shrink until the window becomes valid
            while (freqMap.size() > k) {
                char leftChar = s.charAt(left);

                freqMap.put(leftChar, freqMap.get(leftChar) - 1);

                if (freqMap.get(leftChar) == 0)
                    freqMap.remove(leftChar);

                left++;
            }

            // 3. Calculate the answer
            maxLength = Math.max(maxLength, right - left + 1);

            right++;
        }

        return maxLength;
    }
}
