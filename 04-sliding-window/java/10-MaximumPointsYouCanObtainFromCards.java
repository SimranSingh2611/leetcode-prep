/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - Taking k cards from the ends leaves one contiguous block of length n - k.
 * - Slide across the possible blocks to find the smallest sum to leave behind.
 * Time complexity: O(n) for n cards.
 * Space complexity: O(1) auxiliary space.
 */

// 1423. Maximum Points You Can Obtain from Cards
// https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/
class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int total = 0;
        for (int points : cardPoints) {
            total += points;
        }

        int windowLength = cardPoints.length - k;
        if (windowLength == 0) {
            return total;
        }

        int windowSum = 0;
        for (int i = 0; i < windowLength; i++) {
            windowSum += cardPoints[i];
        }

        int minimumSum = windowSum;
        for (int right = windowLength; right < cardPoints.length; right++) {
            windowSum += cardPoints[right] - cardPoints[right - windowLength];
            minimumSum = Math.min(minimumSum, windowSum);
        }

        return total - minimumSum;
    }
}
