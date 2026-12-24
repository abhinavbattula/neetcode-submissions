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
        if(subRoot==null){
            return true;
        }
        if((root==null && subRoot!=null) ){
            return false;
        }

        if(root.val == subRoot.val && isValidSub(root, subRoot)){
            return true;
        }

        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);

    }

    private boolean isValidSub(TreeNode root, TreeNode sub) {

        if(root == null && sub==null){
            return true;
        }
        if((root==null & sub!=null) || (root!=null&& sub==null) || (root.val!=sub.val)){
            return false;
        }

        return isValidSub(root.left, sub.left) && isValidSub(root.right, sub.right);
    }

    
}
