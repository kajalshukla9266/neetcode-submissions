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
        //hare and turtle approach;
       // finding middle
        ListNode hare =head;
        ListNode turtle=head;
        while(hare.next!=null&&hare.next.next!=null){
            hare=hare.next.next;
            turtle=turtle.next;
        }
        //first half ka starting point 
        ListNode second=turtle.next;
        turtle.next=null;//first half alg hogya
        //reversing the second half
        ListNode prev=null;
        ListNode curr=second;
        ListNode next=null;
        while(curr!=null) {
        next=curr.next;//purani value save
        curr.next=prev;//change pointer
        prev=curr;
        curr=next;
        }
        second=prev; 
        //merging alternate nodes
        ListNode first=head;
        while(second!=null){
            //old value save
          ListNode firstnext=first.next;
            ListNode secondnext=second.next;
            //reordering
            first.next=second;
            second.next=firstnext;
            first=firstnext;
            second=secondnext;
        }
        
    }
}
