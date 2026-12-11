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
    public boolean hasCycle(ListNode head) {
        if(head==null){
            return false;
        }
        ListNode hare=head;
        ListNode turtle=head;
        while(hare!=null&&hare.next!=null){
            turtle=turtle.next;// 1 step
            hare=hare.next.next;//2 step
        if(hare==turtle){//if they meet
            return true;
        }
    }
            return false;
        }
}

