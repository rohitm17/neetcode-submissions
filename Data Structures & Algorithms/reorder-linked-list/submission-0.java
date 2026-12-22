class Solution {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) return;

        Stack<ListNode> st = new Stack<>();
        ListNode h = head;
        while (h != null) {
            st.push(h);
            h = h.next;
        }

        int n = st.size();
        ListNode c1 = head;
        for (int i = 0; i < n / 2; i++) {
            ListNode mid = st.pop();
            mid.next = c1.next;   // pehle next bacha lo
            c1.next = mid;
            c1 = mid.next;        // agla "front" node
        }
        c1.next = null;           // Bug 1 fix: end band karo
    }
}