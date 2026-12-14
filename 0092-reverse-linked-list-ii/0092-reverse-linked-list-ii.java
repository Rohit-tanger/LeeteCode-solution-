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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }

        // 1. Copy all node values into an ArrayList
        List<Integer> values = new ArrayList<>();
        ListNode curr = head;
        while (curr != null) {
            values.add(curr.val);
            curr = curr.next;
        }

        // 2. Reverse the portion from left - 1 to right (subList end is exclusive)
        Collections.reverse(values.subList(left - 1, right));

        // 3. Put the modified values back into the linked list
        curr = head;
        int index = 0;
        while (curr != null) {
            curr.val = values.get(index++);
            curr = curr.next;
        }

        return head;
    }
}