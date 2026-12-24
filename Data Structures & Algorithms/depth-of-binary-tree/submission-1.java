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

        return findDepth(root);
    }

    private int findDepth(TreeNode root) {
        if(root == null) {
            return 0;
        }

        int leftsum = findDepth(root.left);
        int rightsum = findDepth(root.right);

        return 1+Math.max(leftsum , rightsum);

    }
}
