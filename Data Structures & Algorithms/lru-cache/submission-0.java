class LRUCache {
    int cap;
    Node left;
    Node right;
    Map<Integer, Node> map;


    public LRUCache(int capacity) {
        this.cap=capacity;
        map= new HashMap<>();
        Node left = new Node(0,0);
        Node right = new Node(0,0);
        this.left=left;
        this.right=right;
        left.next=right;
        right.prev=left;
    }
    private void remove(Node node) {
        Node prev= node.prev;
        Node next= node.next;
        prev.next=next;
        next.prev=prev;
    }
    
    private void insert(Node node) {
        Node prev = this.right.prev;
        this.right.prev=node;
        node.prev=prev;
        prev.next=node;
        node.next=right;
        
    }
    
    public int get(int key) {
        if(map.containsKey(key)) {
            remove(map.get(key));
            insert(map.get(key));
            return map.get(key).val;
        }

        return -1;
    }
    
    public void put(int key, int value) {

        if(map.containsKey(key)) {
            remove(map.get(key));
        }
        Node node = new Node(key,value);
        map.put(key,node);
        insert(node);

        if(map.size()>cap) {
            Node lru= this.left.next;
            remove(lru);
            map.remove(lru.key);
        }
        
    }
}

class Node {
    int key;
    int val;
    Node prev;
    Node next;
    public Node(int key, int val) {
        this.key=key;
        this.val=val;
    }
}
