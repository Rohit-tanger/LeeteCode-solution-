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
        ArrayList<ListNode> list = new ArrayList<>();

            ListNode temp = head;
            while(temp!=null){
                list.add(temp);
                temp = temp.next;
            }
            int len = list.size();
              if(len == n) return head.next;
            ListNode prev = list.get(len-n-1);
            prev.next =prev.next.next;
            return head;
    }
}