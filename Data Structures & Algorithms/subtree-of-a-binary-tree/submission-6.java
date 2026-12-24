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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        if(subRoot == null) {
            return true;
        }
        if (root == null && subRoot != null) {
            return false;
        }
        if(root.val == subRoot.val && isSameTree(root,subRoot)) {
                return true;
        }
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
       
    }

    private boolean isSameTree (TreeNode left, TreeNode right) {
         if(left == null && right ==null) {
            return true;
         }
         return left!=null && right !=null && left.val ==right.val 
                        && isSameTree(left.left, right.left) && isSameTree(left.right, right.right);
    }
}
