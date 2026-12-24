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
    public int diameterOfBinaryTree(TreeNode root) {

        Node res = findDiameter(root, 0);
        return Math.max(res.leftOrRight, res.combined)-1;
        
    }

    private Node findDiameter (TreeNode root, int val) {
        if(root==null) {
            return new Node(0,0);
        }

        Node left = findDiameter(root.left,val);
        Node right = findDiameter(root.right,val);

        return new Node(Math.max(left.leftOrRight, right.leftOrRight)+1,
                 Math.max(left.leftOrRight+right.leftOrRight+1, Math.max(left.combined, right.combined)));
        
    }

    class Node {
        int leftOrRight;
        int combined;

        public Node(int leftOrRight, int combined ) {
            this.combined=combined;
            this.leftOrRight=leftOrRight;
        }
    }
}
