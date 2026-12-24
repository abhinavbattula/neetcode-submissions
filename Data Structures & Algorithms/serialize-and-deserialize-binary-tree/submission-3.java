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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        List<String> list = new ArrayList<>();
        preorder(root,list);
        return String.join(",", list);        
    }

    private void preorder(TreeNode root, List<String> list){
        if(root==null){
            list.add("N");
            return;
        }
        list.add(String.valueOf(root.val));
        preorder(root.left, list);
        preorder(root.right, list);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] arr = data.split(",");
        int[] i = new int[1];
        
        return helper(arr, i);
    }

    private TreeNode helper(String[] arr, int[] i) {
        if(arr[i[0]].equals("N")){
            i[0]++;
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(arr[i[0]]));
        i[0]++;
        node.left= helper(arr, i);
        node.right=helper(arr, i);

        return node;
    }





}
