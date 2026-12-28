
class LRUCache {

    class Node {
        int key, val;
        Node prev, next;
             Node(int key, int val) {
             this.key = key;
             this.val = val;
             }
    }
    Map<Integer,Node> m;
    
    int curr=0,size=0;
    Node h=null,tail=null;

    public LRUCache(int capacity) {
        this.size = capacity;
        m = new HashMap<Integer,Node>();
        this.h=null;
        this.tail=null;
         
    }
    
    public int get(int key) {
        if(m.containsKey(key)){
          
            Node temp = m.get(key);
            if(temp==tail){
                return m.get(key).val;
            }
            if(temp==h){
                h = h.next;
            }
            Node prev = temp.prev;
            Node next = temp.next;
            if(prev!=null)
                prev.next = next;
            if(next!=null)
                next.prev = prev;
            tail.next = temp;
            temp.next=null;
            temp.prev = tail;
            tail = tail.next;
        
            return m.get(key).val;
        }
        return -1;
    }
    
    public void put(int key, int val) {
        if(curr==0){
            h=new Node(key,val);
            h.prev=null;
            h.next=null;
            tail=h;
            m.put(key,h);
            curr++;
            return;
        }
        if(!m.containsKey(key)){
            Node temp = new Node(key,val);
            temp.prev = tail;
            temp.next=null;
            tail.next = temp;
            tail = tail.next;
            m.put(key,tail);
            curr++;
            if(curr>size){
                m.remove(h.key);
                curr--;
                h=h.next;
                h.prev=null;
            }
        }else{
            Node temp = m.get(key);
            if(temp==tail){
                temp.val = val;
                return ;
            }
            if(temp==h){
                h = h.next;
            }
            temp.val = val;
            Node prev = temp.prev;
            Node next = temp.next;
            if(prev!=null)
                prev.next = next;
            if(next!=null)
                next.prev = prev;
            tail.next = temp;
            temp.prev = tail;
            temp.next=null;
            tail = tail.next;
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */