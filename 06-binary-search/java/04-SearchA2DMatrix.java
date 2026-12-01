/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - The row-major ordering lets me treat the matrix as one sorted array.
 * - I'd binary-search virtual indices and map each midpoint to a row and column without
 *   flattening the data.
 * Time complexity: O(log(RC + 1)) for R rows and C columns.
 * Space complexity: O(1) auxiliary space.
 */

// 74. Search a 2D Matrix
// https://leetcode.com/problems/search-a-2d-matrix/
// NeetCode 150: https://neetcode.io/problems/search-2d-matrix/question?list=neetcode150
/*
 * TYPE: MINIMIZATION -- first flat index with cell value >= target.
 * BOUNDS: lo=-1 (false), hi=rows*cols (virtual true), using long.
 * RESULT: true only when hi is in range and its cell equals target.
 */
// O(log(rows * cols + 1)) time, O(1) auxiliary space. No flattening allocation.
class Solution {
    // minimization
    // answer in high
    // low = lowest invalid value = -1, high = highest valid value = mn
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;

        if (m == 0 || n == 0) {
            return false;
        }

        int low = -1;
        int high = m*n;

        while (low + 1 < high) {
            int mid = low + (high - low)/2;
            int num = matrix[mid/n][mid%n];

            if (num == target)
                return true;
            else if (num > target) {
                high = mid;
            } else {
                low = mid;
            }
        }

        return false;
    }
}
