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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode h,head;
        if(list1==null){
            return list2;
        }
        if(list2==null){
            return list1;
        }

        if(list1.val<=list2.val){
            head = list1;
            h = list2;
        }else{
            head = list2;
            h = list1;
        }
        ListNode prev=null,curr=head;
        while(curr!=null && h!=null){
            
            if(curr.val<=h.val){
                prev=curr;
                curr=curr.next;
                continue;
            }

            ListNode hn = h.next;
            prev.next = h;
            h.next = curr;
            prev=h;
            h = hn;



        }
        if(h!=null){
            prev.next =h;
        }
        return head;

    }
}