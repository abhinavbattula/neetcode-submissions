/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {

        Node dummy = new Node(0);    
        dummy.next= head;
        Map<Node,Node> copy = new HashMap<>();

        while(head!=null) {
            copy.put(head, new Node(head.val));
            head=head.next;
        }

        
       
        Node curr=dummy.next;
        while( curr!=null ) {

            Node workingNode = copy.get(curr);
            workingNode.next= copy.get(curr.next);
            workingNode.random= copy.get(curr.random);
            curr=curr.next;
        }

    return copy.get(dummy.next);
        
    }
}
