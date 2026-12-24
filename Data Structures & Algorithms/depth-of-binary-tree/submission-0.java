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

        return findDepth(root, 0);
    }

    private int findDepth(TreeNode root, int val) {
        if(root == null) {
            return val;
        }

        int leftsum = findDepth(root.left, val+1);
        int rightsum = findDepth(root.right,val+1);

        return Math.max(leftsum , rightsum);

    }
}
