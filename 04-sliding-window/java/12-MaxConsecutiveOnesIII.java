/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - A window can become all ones if it contains at most k zeros.
 * - Shrink when the zero count exceeds the budget, then record the valid length.
 * Time complexity: O(n) because each boundary advances at most n times.
 * Space complexity: O(1) auxiliary space.
 */

// 1004. Max Consecutive Ones III
// https://leetcode.com/problems/max-consecutive-ones-iii/
class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0;
        int zeros = 0;
        int longest = 0;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) {
                zeros++;
            }
            while (zeros > k) {
                if (nums[left] == 0) {
                    zeros--;
                }
                left++;
            }
            longest = Math.max(longest, right - left + 1);
        }
        return longest;
    }
}
