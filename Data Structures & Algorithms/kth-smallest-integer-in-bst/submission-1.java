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
    public int kthSmallest(TreeNode root, int k) {

        List<Integer> list = new ArrayList<>();

    //     inOrder(root, list);

    //     return list.get(k-1);
        
    // }

    // private void inOrder(TreeNode root, List<Integer> list) {
        
    //     if(root== null) {
    //         return;
    //     }

    //     inOrder(root.left, list);
    //     list.add(root.val);
    //     inOrder(root.right, list);
    // }

        Stack<TreeNode> stk = new Stack<>();
        TreeNode curr = root;
        while(curr != null || !stk.isEmpty()) {
            
            while(curr!= null) { 
                stk.push(curr);
                curr= curr.left;
            }
           
            curr =stk.pop();
            if(curr != null) {
                list.add(curr.val);
                curr=curr.right;
            }
            
        }

    return list.get(k-1);

    }
}
