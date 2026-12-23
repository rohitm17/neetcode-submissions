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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int num1=0,num2=0,rem=0,sum=0;
        sum = l1.val + l2.val;
        rem = sum%10;
        sum=sum/10;
        l1=l1.next;
        l2=l2.next;
        ListNode head = new ListNode(rem);
        ListNode h = head;
        while(l1!=null && l2!=null){
            sum += l1.val+l2.val;
            rem = sum%10;
            h.next = new ListNode(rem);
            sum = sum/10;
            h = h.next;
            l1=l1.next;
            l2=l2.next;
        }
        while(l1!=null){
            sum+= l1.val;
            rem = sum%10;
            h.next = new ListNode(rem);
            sum = sum/10;
            h = h.next;
            l1=l1.next;

        }
        while(l2!=null){
             sum+= l2.val;
            rem = sum%10;
            h.next = new ListNode(rem);
            sum = sum/10;
            h = h.next;
            l2=l2.next;

        }
        if(sum!=0){
            h.next = new ListNode(sum);
        }
        return head;
    }
}
