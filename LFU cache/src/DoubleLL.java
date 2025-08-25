public class DoubleLL {
    Node head;
    Node tail;
    int listSize;

    DoubleLL(){
        this.head = new Node(0,0);
        this.tail = new Node(0,0);
        this.head.next = this.tail;
        this.tail.prev = this.head;
    }

    public void addNode(Node node){
        //insert the current node at the head
        node.next = this.head.next;
        this.head.prev = node;
        node.prev = head;
        this.head.next = node;
        this.listSize++;
    }

    public void removeNode(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
        listSize--;
    }
}
