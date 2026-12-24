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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

       ListNode dummy = new ListNode(-1);

       ListNode worker = dummy;

       while(list1 != null && list2 != null) {

            if(list1.val<=list2.val){
                worker.next=list1;
                list1=list1.next;
            } else{
                worker.next=list2;
                list2=list2.next;
            }
            worker=worker.next;
       }
        if(list1==null){
            worker.next=list2;
        }
        else{
            worker.next=list1;
        }
        
        return dummy.next;
    }
}