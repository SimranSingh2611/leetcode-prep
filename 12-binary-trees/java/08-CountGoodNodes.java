/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd pass the largest value seen on the root-to-node path into each call.
 * - A node is good when its value is at least that maximum, and each child receives the updated
 *   path state.
 * Time complexity: O(n) for n nodes.
 * Space complexity: O(h) recursive stack for height h.
 */

// 1448. Count Good Nodes in Binary Tree
// https://leetcode.com/problems/count-good-nodes-in-binary-tree/
// NeetCode 150: https://neetcode.io/problems/count-good-nodes-in-binary-tree/question?list=neetcode150
// Solution; input preserved.
import java.util.*;

class Solution {
    public int goodNodes(TreeNode root) {
        return dfs(root, root.val);
    }

    private int dfs(TreeNode root, int maxSoFar) {
        if (root == null)
            return 0;

        int count = 0;
        
        if (root.val >= maxSoFar) {
            count = 1;
        }

        maxSoFar = Math.max(maxSoFar, root.val);

        count += dfs(root.left, maxSoFar);
        count += dfs(root.right, maxSoFar);

        return count;
    }
}
