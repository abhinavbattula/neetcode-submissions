/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node == null){
            return node;
        }

        Map<Node, Node> map = new HashMap<>();
        return dfs(node, map);
    }

    private Node dfs(Node root, Map<Node,Node> map) {
        
        if(map.containsKey(root)){
            return map.get(root);
        }

        map.put(root, new Node(root.val));

        for(Node n : root.neighbors){
            map.get(root).neighbors.add(dfs(n, map));
        }
        return map.get(root); 
    }
}













