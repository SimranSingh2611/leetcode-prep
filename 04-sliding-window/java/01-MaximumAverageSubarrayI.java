/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd compute the first length-k sum and slide by adding the entering value and subtracting
 *   the leaving one.
 * - All windows have the same size, so maximizing their sum also maximizes their average.
 * Time complexity: O(n) for n values.
 * Space complexity: O(1) auxiliary space.
 */

// 643. Maximum Average Subarray I
// https://leetcode.com/problems/maximum-average-subarray-i/
// O(n) time and O(1) space.
class Solution {
    public double findMaxAverage(int[] nums, int k) {

       int left = 0, right = 0;

       int n = nums.length;
       double sum = 0.0;
       double maxAvg = (double) Integer.MIN_VALUE;

       while(right < n) {

        sum += nums[right];

        if (right - left + 1 < k) {
            right++;
        } else if (right - left + 1 == k) {
            double avg = sum / k;
            maxAvg = Math.max(maxAvg, avg);
            sum -= nums[left];
            left++;
            right++;
        }
       }

       return maxAvg;
    }
}

