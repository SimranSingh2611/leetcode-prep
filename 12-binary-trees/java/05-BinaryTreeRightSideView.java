/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd visit right children before left children in DFS.
 * - The first node reached at each depth is the visible one, so I'd record only previously
 *   unseen depths.
 * Time complexity: O(n) for n nodes.
 * Space complexity: O(h) auxiliary stack and O(h) output for tree height h.
 */

// 199. Binary Tree Right Side View
// https://leetcode.com/problems/binary-tree-right-side-view/
// NeetCode 150: https://neetcode.io/problems/binary-tree-right-side-view/question?list=neetcode150
// Solution; input preserved.
import java.util.*;

class Solution {
    public List<Integer> rightSideView(TreeNode root) {

        List<Integer> out = new ArrayList<>();
        if (root == null)
            return out;
        
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);

        while(!q.isEmpty()) {
            int size = q.size();
            List<Integer> level = new ArrayList<>();
            while(size > 0) {
                TreeNode tn = q.remove();
                level.add(tn.val);

                if (tn.left != null)
                    q.add(tn.left);
                if (tn.right != null)
                    q.add(tn.right);
                
                size--;
            }
            out.add(level.get(level.size() - 1));
        }
        return out;
    }
}
