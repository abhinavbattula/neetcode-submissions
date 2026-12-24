/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseList(ListNode head) {


        ListNode workerNode= head;
        ListNode prevNode=null;

        while(workerNode!=null) {
            
            ListNode temp=workerNode.next;
            workerNode.next=prevNode;
            prevNode=workerNode;
            workerNode=temp;
        }

        return prevNode;
    }
}
