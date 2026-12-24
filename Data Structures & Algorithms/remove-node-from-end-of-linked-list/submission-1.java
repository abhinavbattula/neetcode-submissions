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
    public ListNode removeNthFromEnd(ListNode head, int n) {

        ListNode dummy= new ListNode();
        dummy.next=head;

            ListNode right= head;
            int count=n;
            while(count>0){
                right=right.next;
                count--;
            }

        ListNode left =dummy;

        while(right!=null){
            left=left.next;
            right=right.next;
        }

        left.next=left.next.next;

        return dummy.next;

    }         
}
