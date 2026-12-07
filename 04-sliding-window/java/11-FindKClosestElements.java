/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - In a sorted range, a farthest value is at one of the endpoints.
 * - Discard the farther endpoint until k values remain. On a tie discard the right endpoint.
 * Time complexity: O(n - k) endpoint comparisons and O(k) to build the output.
 * Space complexity: O(1) auxiliary space, plus O(k) output.
 */

// 658. Find K Closest Elements
// https://leetcode.com/problems/find-k-closest-elements/
// NeetCode 250: https://neetcode.io/problems/find-k-closest-elements/question?list=neetcode250
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int left = 0;
        int right = arr.length - 1;

        while (right - left + 1 > k) {
            long leftDistance = Math.abs((long) arr[left] - x);
            long rightDistance = Math.abs((long) arr[right] - x);
            if (leftDistance > rightDistance) {
                left++;
            } else {
                right--;
            }
        }

        List<Integer> closest = new ArrayList<>(k);
        for (int i = left; i <= right; i++) {
            closest.add(arr[i]);
        }
        return closest;
    }
}
