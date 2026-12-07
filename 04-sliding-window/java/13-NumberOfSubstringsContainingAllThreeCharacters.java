/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - For each right endpoint, shrink until the window loses one of a, b, or c.
 * - Every start before left still covers all three characters, so add left to the answer.
 * Time complexity: O(n) for a string of length n.
 * Space complexity: O(1) auxiliary space for the three counts.
 */

// 1358. Number of Substrings Containing All Three Characters
// https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/
class Solution {
    public int numberOfSubstrings(String s) {
        int[] frequency = new int[3];
        int left = 0;
        int count = 0;

        for (int right = 0; right < s.length(); right++) {
            frequency[s.charAt(right) - 'a']++;
            while (frequency[0] > 0 && frequency[1] > 0 && frequency[2] > 0) {
                frequency[s.charAt(left) - 'a']--;
                left++;
            }
            // left is the first start that lacks at least one required character.
            count += left;
        }
        return count;
    }
}
