/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd compute child heights once in postorder.
 * - Their sum gives the longest path through the current node in edges, while the returned
 *   height keeps only one extendable branch.
 * Time complexity: O(n) for n nodes.
 * Space complexity: O(h) recursive stack for height h.
 */

// 543. Diameter of Binary Tree
// https://leetcode.com/problems/diameter-of-binary-tree/
// NeetCode 150: https://neetcode.io/problems/binary-tree-diameter/question?list=neetcode150
// O(n) time, O(h) recursion stack. Input preserved; state resets per call.
class Solution {
    int max = Integer.MIN_VALUE;
    public int diameterOfBinaryTree(TreeNode root) {
        diameterOfBinaryTreeHelper(root);
        return max - 1; // nodes=edges+1, i.e; edges=nodes-1
    }
    
    private int diameterOfBinaryTreeHelper(TreeNode root) {
        // Base Condition
        if (root == null) {
            return 0;
        }
        
        int ldia = diameterOfBinaryTreeHelper(root.left);
        int rdia = diameterOfBinaryTreeHelper(root.right);
        // We have two choices here:
        // 1. The path passes from the root node.
        // 2. The path does not pass from the root node. 
        int temp = Math.max(ldia, rdia) + 1; // Choice 1
        max = Math.max(max, ldia + rdia + 1); // Choice 2
        // Return temp bcoz the function ultimately needs to return the value to its upper parent
        // in the tree
        return temp;
    }
}