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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        
        if(preorder.length ==0 || inorder.length==0) {
            return null;
        }

        int rootVal = preorder[0];
        TreeNode root = new TreeNode(rootVal);

        int mid=-1;
        for(int i=0 ; i<inorder.length; i++) {
            if(preorder[0]==inorder[i]){
                mid=i;
                break;
            }
        }
        int[] preorderLeft = Arrays.copyOfRange(preorder, 1, mid+1);
        int[] inorderLeft = Arrays.copyOfRange(inorder, 0, mid);

        int[] preorderRight = Arrays.copyOfRange(preorder, mid+1, preorder.length);
        int[] inorderRight= Arrays.copyOfRange(inorder, mid+1, inorder.length);

        root.left= buildTree(preorderLeft, inorderLeft);
        root.right= buildTree(preorderRight, inorderRight);

        return root;

    }
}
