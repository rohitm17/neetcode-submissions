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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null){
            return null;
        }
        int size=0;
        ListNode h = head;
        while(h!=null){
            size++;
            h = h.next;
        }
        if(n==size){
            return head.next;
        }

        int index=0, nodeIndex = size-n-1;
        ListNode curr=head;
        while(curr!=null && index!=nodeIndex){
            curr=curr.next;
            index++;
        }
        curr.next = curr.next.next;
        return head;
    }
}
