/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd let each subtree return a target it contains or the ancestor already found inside it.
 * - If both child calls return a target, the current node is their split point; otherwise I'd
 *   propagate the non-null result.
 * Time complexity: O(n) worst case for n nodes.
 * Space complexity: O(h) recursive stack for height h.
 */

// 236. Lowest Common Ancestor of a Binary Tree
// https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/
// Solution; compare node references, not values.
import java.util.*;

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        
        
        Stack<TreeNode> s = new Stack<>();
        Map<TreeNode, TreeNode> nodeToParent = new HashMap<>();
        
        s.push(root);
        nodeToParent.put(root, null);
        
        while(!s.isEmpty()) {
            TreeNode node = s.pop();
            if (node.left != null) {
                s.push(node.left);
                nodeToParent.put(node.left, node);
            }
            if (node.right != null) {
                s.push(node.right);
                nodeToParent.put(node.right, node);
            }
        }
        
        Set<TreeNode> ancestorsOfP = new HashSet<>();
        while(p != null) {
            ancestorsOfP.add(p);
            p = nodeToParent.get(p);
        }
        
        while(!ancestorsOfP.contains(q)) {
            q = nodeToParent.get(q);
        }
        
        return q;
    }
}
