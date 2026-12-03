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
    public ListNode rotateRight(ListNode head, int k) {

        // edge cases
        if(head==null || k==0 || head.next ==null) return head;
        // len and tail pta karo

        ListNode  tail= head;
        int  len = 1;
        while(tail.next!=null){
            tail = tail.next;
            len++;
        }

        // make it circular
        k = k%len;
        if(k==0) return head;
        tail.next = head;

        int newlen = len-k-1;
// find new tail
        ListNode newtail = head;
        for(int i=0;i<newlen;i++){
            newtail = newtail.next;
        }

        //break the cycle

        ListNode newhead = newtail.next;
        newtail.next =null;

        return newhead;
    }
}