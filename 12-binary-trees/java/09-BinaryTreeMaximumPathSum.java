/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd return one extendable branch gain from each subtree, ignoring negative child gains.
 * - At each node I'd separately test a complete path using both children; a negative initial
 *   best preserves all-negative answers.
 * Time complexity: O(n) for n nodes.
 * Space complexity: O(h) recursive stack for height h.
 */

// 124. Binary Tree Maximum Path Sum
// https://leetcode.com/problems/binary-tree-maximum-path-sum/
// NeetCode 150: https://neetcode.io/problems/binary-tree-maximum-path-sum/question?list=neetcode150
// Solution resets state on every call; tree/Kadane-style hybrid.
import java.util.*;

class Solution {
    int max = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        maxPathSumHelper(root);
        return max;        
    }
    
    private int maxPathSumHelper(TreeNode root) {
        // Base Condition
        if (root == null)
            return 0;
        
        // Hypothesis
        int maxPathSumFromLeftSubTree = maxPathSumHelper(root.left);
        int maxPathSumFromRightSubTree = maxPathSumHelper(root.right);
        
        // Induction
        int temp = Math.max((Math.max(maxPathSumFromLeftSubTree, maxPathSumFromRightSubTree) + root.val), root.val);
        int ans = Math.max(temp, maxPathSumFromLeftSubTree + maxPathSumFromRightSubTree + root.val);
        max = Math.max(max, ans);
        return temp;
    }
}
