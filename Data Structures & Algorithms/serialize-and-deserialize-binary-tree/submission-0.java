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
        dfsSer(root, list);
        return String.join(",",list);
        
    }
    private void dfsSer(TreeNode root, List<String> list) { // PreOrder Travarsal
        if(root== null){
            list.add("N");
            return ;
        }

        list.add(String.valueOf(root.val));
        dfsSer(root.left, list);
        dfsSer(root.right, list);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) { // Preorder traversal
        String[] arr = data.split(",");
        int[] i={0};
       return  dfsDes(arr, i);
    }
    private TreeNode dfsDes(String[] arr, int[] i) {
        if(arr[i[0]].equals("N")){
            i[0]++;
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(arr[i[0]]));
        i[0]++;
        root.left= dfsDes(arr,i);
        root.right=dfsDes(arr,i);

        return root;
    }
}
