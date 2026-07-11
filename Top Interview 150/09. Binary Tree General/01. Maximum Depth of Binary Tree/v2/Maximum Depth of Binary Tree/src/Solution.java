/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {

    public int maxDepth(TreeNode root) {

        //handles edge case
        if (root == null) return 0;

        //calculates depth both sides of the tree
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        //return the larger depth
        return 1 + Math.max(leftDepth, rightDepth);
    }
}