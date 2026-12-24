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

        if(root == null){
            return 0;
        }

        Queue<TreeNode> queue = new LinkedList<>();

        int level = 0;
        queue.add(root);

        while(!queue.isEmpty()) {
            level++;

            int size = queue.size();
            int i=0;
            while(i<size) {
                TreeNode node = queue.poll();
                if(node.left!=null) {
                    queue.add(node.left);
                }
                if(node.right!=null) {
                    queue.add(node.right);
                }    
                i++;
            }
        }
        return level;

        // return findDepth(root);
    }

    // private int findDepth(TreeNode root) {
    //     if(root == null) {
    //         return 0;
    //     }

    //     int leftsum = findDepth(root.left);
    //     int rightsum = findDepth(root.right);

    //     return 1+Math.max(leftsum , rightsum);

    // }
}
