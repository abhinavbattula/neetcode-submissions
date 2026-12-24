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
    public int goodNodes(TreeNode root) {
        int[] res = new int[1];

        dfs(root, root.val, res); //dont use dfs(root, -1 , res)
        return res[0];    
    }

    private void dfs(TreeNode root, int prevMax, int[]res){
        if(root==null){
            return;
        }
        if(root.val>=prevMax){
            res[0]=res[0]+1;
            prevMax= root.val;
        }
        dfs(root.left, prevMax, res);
        dfs(root.right, prevMax, res);

    }
}
