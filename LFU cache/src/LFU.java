import java.util.HashMap;

public class LFU {
    public HashMap<Integer,Node> cache;
    public HashMap<Integer,DoubleLL> list;
    public int capacity;
    public int minFreq;

    LFU(int capacity){
        cache = new HashMap<>();
        list = new HashMap<>();
        this.capacity = capacity;
        this.minFreq = 0;
    }

    public int get(int key){
        if(this.cache.containsKey(key)){
            Node node = this.cache.get(key);
            updateNode(node);
            return node.value;
        }else{
            return -1;
        }
    }

    public void put(int key, int value){
        if(this.cache.containsKey(key)){
            Node node = this.cache.get(key);
            node.value = value;
            updateNode(node);
            return;
        }

        Node newNode = new Node(key,value);
        if(this.cache.size() == this.capacity){
            DoubleLL dlist = this.list.get(minFreq);
            this.cache.remove(dlist.tail.prev.key);
            dlist.removeNode(dlist.tail.prev);
        }

        this.minFreq = 1;
        DoubleLL newLRUList = list.getOrDefault(this.minFreq, new DoubleLL());
        newLRUList.addNode(newNode);
        this.cache.put(key,newNode);
        list.put(this.minFreq, newLRUList);
        return;
    }

    public void updateNode(Node node){
        int frequency = node.frequency;
        DoubleLL lru_list = this.list.get(frequency);
        lru_list.removeNode(node);
        if(this.minFreq == frequency && lru_list.listSize == 0){
            this.minFreq++;
        }

        node.frequency++;
        DoubleLL newLRUList = this.list.getOrDefault(node.frequency, new DoubleLL());
        newLRUList.addNode(node);
        this.list.put(node.frequency, newLRUList);
    }
}
