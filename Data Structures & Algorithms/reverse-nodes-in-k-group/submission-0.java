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
    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode dummy = new ListNode();
        dummy.next= head;
        ListNode groupPrev= dummy;

        while(true) {
            ListNode kth= getKthNode(groupPrev, k);

            if(kth==null){
                break;
            }

            ListNode groupNext=kth.next;
            ListNode prev=kth.next;
            ListNode curr=groupPrev.next;

            while(curr!=groupNext) {
                ListNode temp = curr.next;
                curr.next=prev;
                prev=curr;
                curr= temp;
            }

            ListNode tmp = groupPrev.next;
            groupPrev.next= prev;
            groupPrev = tmp;
        }
        return dummy.next;
        
    }

    private ListNode getKthNode(ListNode curr, int k) {
        
        while(curr !=null && k>0) {
            curr= curr.next;
            k--;
        } 
        return curr;
    }
}
