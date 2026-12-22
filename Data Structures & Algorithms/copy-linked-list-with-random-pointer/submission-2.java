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
        // if(head.next==null){
        //     return new Node(head.val);
        // }
        Map<Node,Node> m = new HashMap<>();
        Map<Node,Integer> mIndex = new HashMap<>();
        int n=0;
        Node h = head;
        while(h!=null){
            m.put(h,h.random);
            mIndex.put(h,n);
            n++;
            h = h.next;
        }
        h=head.next;
       Map<Integer,Node> newIndex = new HashMap<>();
       Node nn = new Node(head.val);
       Node res = nn;
        n=0;
        newIndex.put(n,nn);
       while(h!=null){
        Node neww = new Node(h.val);
        n++;
        nn.next = neww;
        nn = nn.next;
        newIndex.put(n,nn);
        h=h.next;

       }
       h=head;
       nn=res;
       while(h!=null){
        nn.random=newIndex.get( mIndex.get( m.get(h)));
        nn = nn.next;
        h=h.next;
       }
       return res;

    }
}
