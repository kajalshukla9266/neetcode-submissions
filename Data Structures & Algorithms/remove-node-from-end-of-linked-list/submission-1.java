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
        if(head.next==null){//ek element hai toh vahi ho jayega dlt
            return null;
        }
        //size
        int size=0;
        ListNode curr=head;
        while(curr!=null){
       curr=curr.next;
       size++;
        }
        //when the first element is target it should not be printed
        if(n==size){
            return head.next;
        }
        //delete 
        ListNode prev=head;//start kro dhundhna prev 1st se
        int indextosearch=size-n;//prev nikalne ka formula
        int i=1;//start counting
        while(i<indextosearch){//jb tk prev tk ni pohoche
        prev=prev.next;
        i++;
        }
        prev.next=prev.next.next;//remove the target
    return head;
    }
}
