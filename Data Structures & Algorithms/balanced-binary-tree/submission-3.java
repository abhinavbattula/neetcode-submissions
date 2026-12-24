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
        
        return findNode(root).isBalanced;

    }

    private Node findNode(TreeNode root) {
        if(root==null){
            return new Node(true, 0);
        }

        Node left= findNode(root.left);
        Node right= findNode(root.right);

        Node curNode= null;

        if(Math.abs(left.leftOrRight-right.leftOrRight)>1 || !left.isBalanced || !right.isBalanced){
            curNode = new Node(false, 1+Math.max(left.leftOrRight,right.leftOrRight));
            return curNode;
        }
        else {
            curNode = new Node(true, 1+Math.max(left.leftOrRight,right.leftOrRight));
            return curNode;
        }

    }

    class Node {
        boolean isBalanced;
        int leftOrRight;

        public Node(boolean isBalanced, int leftOrRight){
            this.isBalanced= isBalanced;
            this.leftOrRight=leftOrRight;
        }
    }
}
