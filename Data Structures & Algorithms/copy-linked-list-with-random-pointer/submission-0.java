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
        if(head==null){
            return null;
        }
        //creating newnodes
        HashMap<Node,Node> map=new HashMap<>();
        Node curr=head;//using curr as a helper to traverse
        while(curr!=null){
            Node newNode=new Node(curr.val);
            map.put(curr,newNode);
            curr=curr.next;
        }
      // copy of next and random in copied LL
      curr=head;//vapis se head pe lao curr ko
      while(curr!=null){
      Node copy=map.get(curr);
      copy.next=map.get(curr.next);
       copy.random=map.get(curr.random);
    curr=curr.next;
        }
    return map.get(head);
}
}
