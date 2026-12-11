class LRUCache {

    class Node{
        int key;
        int value;
        Node prev;
        Node next;

  Node(int key ,int value){
    this.key=key;
    this.value=value;
  }
}
  private HashMap<Integer,Node>map;
  private Node head;
  private Node tail;
  private int capacity;
    public LRUCache(int capacity) {
     this.capacity=capacity;
     map=new HashMap<>();//hashmap empty create kra
     head=new Node(0,0);
     tail=new Node(0,0);
     head.next=tail;
     tail.prev=head;   
    }
    private void insertAtEnd(Node node){
        Node last=tail.prev;
        last.next=node;//insert
        node.prev=last;

        node.next=tail;
        tail.prev=node;
    }
    private void remove(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }
    private void moveToEnd(Node node){
        remove(node);
        insertAtEnd(node);
    }
    public int get(int key) {
        if(!map.containsKey(key)){
            return-1;
        }
        Node node=map.get(key);
        moveToEnd(node);
        return node.value;
    }
    //entry dalo and update
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node=map.get(key);
            node.value=value;

            moveToEnd(node);
        }else{
            Node newNode=new Node(key,value);

            map.put(key,newNode);
            insertAtEnd(newNode);
            if(map.size()>capacity){ 
            Node Lru=head.next;
            remove(Lru);
            map.remove(Lru.key);
        }
        }
    } 
    }

