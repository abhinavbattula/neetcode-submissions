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
    public boolean isValidBST(TreeNode root) {

        int leftVal= Integer.MIN_VALUE;
        int rightVal = Integer.MAX_VALUE;
        
        return isBst(leftVal, rightVal, root);
    }

    private boolean isBst(int leftVal, int rightVal, TreeNode root) {

        if(root == null) {
            return true;
        }

        return root.val > leftVal && root.val< rightVal &&
                 isBst(leftVal, root.val, root.left) &&
                 isBst(root.val, rightVal, root.right);
    }

}
