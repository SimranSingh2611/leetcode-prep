/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd store each character's latest index while expanding the right edge.
 * - A repeat inside the window moves the left edge just beyond its previous occurrence, and the
 *   left edge never moves backward.
 * Time complexity: O(n) for string length n.
 * Space complexity: O(1) for the primary 128-entry ASCII array; a generalized map uses O(A) for
 *   A distinct characters.
 */

// 3. Longest Substring Without Repeating Characters
// https://leetcode.com/problems/longest-substring-without-repeating-characters/
// NeetCode 150: https://neetcode.io/problems/longest-substring-without-duplicates/question?list=neetcode150
import java.util.Arrays;

// O(n) time and O(1) space for the problem's ASCII character set.
class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0)
            return 0;

        Set<Character> hs = new HashSet<>();
        int left = 0, right = 0;
        int maxLength = Integer.MIN_VALUE;
        while(right < s.length()) {
            char rightChar = s.charAt(right);

            if (!hs.contains(rightChar)) {
                hs.add(rightChar);
                right++;
                maxLength = Math.max(maxLength, hs.size());
            } else {
                char leftChar = s.charAt(left);
                hs.remove(leftChar);
                left++;
            }
        }
        return maxLength;
    }
}

