/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd maintain the sum of the next or previous abs(k) elements, depending on the sign.
 * - Modulo indexing slides that window around the circle; k = 0 produces zeros.
 * Time complexity: O(n) under the guarantee abs(k) < n.
 * Space complexity: O(1) auxiliary state, plus O(n) output.
 */

// 1652. Defuse the Bomb
// https://leetcode.com/problems/defuse-the-bomb/
// O(n) time and O(n) output space. The problem guarantees |k| < n.
class Solution {
    public int[] decrypt(int[] code, int k) {
        int n = code.length;
        int[] result = new int[n];

        // Base case
        if (k == 0) {
            return result;
        }

        // Determine the initial window boundaries
        int start = k > 0 ? 1 : n + k;
        int end = k > 0 ? k : n - 1;

        // Calculate the initial window sum
        int windowSum = 0;

        for (int index = start; index <= end; index++) {
            windowSum += code[index % n];
        }

        // Slide the window
        for (int i = 0; i < n; i++) {

            // Store the current window sum
            result[i] = windowSum;

            // Remove the outgoing element
            windowSum -= code[start % n];

            // Shift the window to the right
            start++;
            end++;

            // Add the incoming element
            windowSum += code[end % n];
        }

        return result;
    }
}

