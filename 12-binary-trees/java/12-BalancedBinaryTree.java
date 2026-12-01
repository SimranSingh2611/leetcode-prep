/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd return a subtree height when balanced and minus one when unbalanced.
 * - Combining balance checking with height calculation avoids rescanning subtrees, and the
 *   failure marker propagates immediately.
 * Time complexity: O(n) for n nodes.
 * Space complexity: O(h) recursive stack for height h.
 */

// 110. Balanced Binary Tree
// https://leetcode.com/problems/balanced-binary-tree/
// NeetCode 150: https://neetcode.io/problems/balanced-binary-tree/question?list=neetcode150
// O(n) time, O(h) recursion stack. Input preserved.
class Solution {
    public boolean isBalanced(TreeNode root) {
        if (root == null)
            return true;

        return Math.abs(height(root.left) - height(root.right)) <= 1 && isBalanced(root.left) && isBalanced(root.right);
    }

    private int height(TreeNode root) {
        if (root == null)
            return 0;
        
        return 1 + Math.max(height(root.left), height(root.right));
    }
}

