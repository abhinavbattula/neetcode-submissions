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

        if(preorder.length==0 || inorder.length==0){
            return null;
        }

        TreeNode node = new TreeNode(preorder[0]);

        int rootIndex=-1;

        for(int i=0; i<inorder.length; i++){
            if(inorder[i]==preorder[0]){
                rootIndex=i;
            }
        }

        if(rootIndex==-1){
            return node;
        }

        int[] leftPre = Arrays.copyOfRange(preorder, 1, rootIndex+1);
        int[] leftIn = Arrays.copyOfRange(inorder, 0, rootIndex);

        int[] rightPre = Arrays.copyOfRange(preorder, rootIndex+1, preorder.length);
        int[] rightIn = Arrays.copyOfRange(inorder, rootIndex+1, inorder.length);

        node.left= buildTree(leftPre, leftIn);
        node.right= buildTree(rightPre,rightIn);
        
        return node;

    }
}
