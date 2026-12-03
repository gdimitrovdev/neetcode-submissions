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
        int carry = 0;
        ListNode ans = new ListNode();
        ListNode pointer = ans;

        while (l1 != null && l2 != null) {
            pointer.next = new ListNode(l1.val + l2.val + carry);
            pointer = pointer.next;
            l1 = l1.next;
            l2 = l2.next;

            if (pointer.val >= 10) {
                pointer.val -= 10;
                carry = 1;
            } else {
                carry = 0;
            }
        }

        while (l1 != null) {
            pointer.next = new ListNode(l1.val + carry);
            pointer = pointer.next;
            l1 = l1.next;

            if (pointer.val >= 10) {
                pointer.val -= 10;
                carry = 1;
            } else {
                carry = 0;
            }
        }

        while (l2 != null) {
            pointer.next = new ListNode(l2.val + carry);
            pointer = pointer.next;
            l2 = l2.next;

            if (pointer.val >= 10) {
                pointer.val -= 10;
                carry = 1;
            } else {
                carry = 0;
            }
        }

        if (carry == 1) {
            pointer.next = new ListNode(1);
        }

        return ans.next;
    }
}
