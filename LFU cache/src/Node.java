public class Node {
    public int value;
    public int key;
    public int frequency;
    Node next;
    Node prev;

    Node(int key, int value){
        this.key = key;
        this.value = value;
        this.frequency = 1;
        this.next = null;
        this.prev = null;
    }
}
