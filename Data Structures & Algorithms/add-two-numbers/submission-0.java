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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy=new ListNode(0);//starting mein dal denge
        ListNode current=dummy;//ye ghumega LL mein
        int carry=0;
        while(l1!=null||l2!=null||carry!=0){//koi bhi condition true hui then
        int sum=carry;
        if(l1!=null){
            sum+=l1.val;
            l1=l1.next;//update 
               }
         if(l2!=null){
                sum+=l2.val;
                l2=l2.next;
               }
        
            int digit=sum%10;//last digit of sum & output
            carry=sum/10;//1st digit and carry jo next addition mein jayega
           current.next =new ListNode(digit);//matlb next listnode ke liye space and usme store hoga koi digit i.e next digit of output
           current=current.next;
        }
           return dummy.next;//first position chhodke sara output return
          
    }
}
