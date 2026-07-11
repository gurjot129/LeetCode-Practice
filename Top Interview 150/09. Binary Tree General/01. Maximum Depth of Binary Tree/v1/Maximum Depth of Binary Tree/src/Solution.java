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

    //creates and initializes variables
    private int maxDepthNum = 0;

    public int maxDepth(TreeNode root) {
        return Math.max(maxDepth(root, 1), this.maxDepthNum);
    }

    //utilizes recursion to calculate the max depth of the tree
    private int maxDepth(TreeNode root, int currDepth) {

        //if root is null, simply return go back to parent node and subtract from current depth
        if(root == null) {
            return --currDepth;
        }

        ++currDepth;

        //if left node isn't null, go further into left node
        if(root.left != null) {
            this.maxDepthNum = Math.max(this.maxDepthNum, currDepth);
            currDepth = maxDepth(root.left, currDepth);
        }

        ////if left node isn't null, go further into right node
        if(root.right != null) {
            this.maxDepthNum = Math.max(this.maxDepthNum, currDepth);
            currDepth = maxDepth(root.right, currDepth);
        }

        return --currDepth;
    }
}