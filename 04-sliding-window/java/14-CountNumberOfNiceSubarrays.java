/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - Exactly k odd values equals at most k minus at most k - 1.
 * - Once the window meets an at-most budget, every start from left through right is valid.
 * Time complexity: O(n) across two window scans.
 * Space complexity: O(1) auxiliary space.
 */

// 1248. Count Number of Nice Subarrays
// https://leetcode.com/problems/count-number-of-nice-subarrays/
class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return countAtMost(nums, k) - countAtMost(nums, k - 1);
    }

    private int countAtMost(int[] nums, int maxOdds) {
        if (maxOdds < 0) {
            return 0;
        }

        int left = 0;
        int odds = 0;
        int count = 0;
        for (int right = 0; right < nums.length; right++) {
            odds += nums[right] & 1;
            while (odds > maxOdds) {
                odds -= nums[left] & 1;
                left++;
            }
            count += right - left + 1;
        }
        return count;
    }
}
