/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd measure the container formed by the current endpoints.
 * - Only moving the shorter wall can improve the limiting height, since every move reduces the
 *   width.
 * Time complexity: O(n) for n heights.
 * Space complexity: O(1) auxiliary space.
 */

// 11. Container With Most Water
// https://leetcode.com/problems/container-with-most-water/
// NeetCode 150: https://neetcode.io/problems/max-water-container/question?list=neetcode150
// O(n) time and O(1) space.
class Solution {
    public int maxArea(int[] height) {

        // Start with the maximum possible width
        int left = 0;
        int right = height.length - 1;

        int max = 0;

        while (left < right) {

            // Calculate current container area
            int width = right - left;

            int minHeight = Math.min(height[left],height[right]);

            int area = minHeight * width;

            // Update maximum area
            max = Math.max(max, area);

            // Move the shorter wall
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return max;
    }
}

