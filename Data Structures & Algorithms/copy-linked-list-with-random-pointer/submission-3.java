class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return null;

        Map<Node, Node> map = new HashMap<>();

        // Pass 1: copies banao
        for (Node h = head; h != null; h = h.next) {
            map.put(h, new Node(h.val));
        }

        // Pass 2: next aur random jodo
        for (Node h = head; h != null; h = h.next) {
            Node copy = map.get(h);
            copy.next = map.get(h.next);       // h.next null ho to null milega
            copy.random = map.get(h.random);   // h.random null ho to null milega
        }

        return map.get(head);
    }
}