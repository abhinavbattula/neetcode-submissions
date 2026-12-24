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
    public boolean isBalanced(TreeNode root) {

        return findHeight(root).isBalanced;
 
    }

    private Node findHeight(TreeNode root) {

        if(root==null) {
            return new Node(true,0);
        }

        Node left= findHeight(root.left);
        Node right= findHeight(root.right);

        boolean isBalanced =false;

        if(left.isBalanced && right.isBalanced && Math.abs(left.height-right.height)<=1) {
            isBalanced=true;
        }

        return new Node(isBalanced, 1+Math.max(left.height,right.height)); 
    }

    class Node {
        boolean isBalanced;
        int height;

        public Node(boolean isBalanced, int height) {
            this.isBalanced=isBalanced;
            this.height=height;
        }
    }
}
