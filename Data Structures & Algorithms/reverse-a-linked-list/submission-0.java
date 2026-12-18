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
    public ListNode reverseList(ListNode head) {
        ListNode h = head;
        ListNode prev=null;
        while(head!=null){
           h = head;
           head = head.next;
           h.next = prev;
           prev = h;
          
        }
        return h;
        
    }
}
