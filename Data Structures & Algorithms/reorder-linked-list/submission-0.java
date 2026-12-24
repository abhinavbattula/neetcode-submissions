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
    public void reorderList(ListNode head) {

        ListNode first = head.next;
        ListNode second = head;

        while(first!=null && first.next!=null) {
            first=first.next.next;
            second=second.next;
        }

        ListNode secHead = second.next;
        second.next=null;
        ListNode prev=null;

        ListNode curr=secHead;
        while(curr!=null){
            ListNode temp=curr.next;
            curr.next=prev;
            prev= curr;
            curr=temp;
        }
         first=head;
         second=prev;
        
        while(second!=null) {
            ListNode temp1=first.next;
            ListNode temp2 = second.next;

            first.next=second;
            second.next=temp1;

            first=temp1;
            second=temp2;

        }
        
    }
}
