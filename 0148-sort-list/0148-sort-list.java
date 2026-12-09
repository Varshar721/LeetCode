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
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
    return head;
}

ListNode mid = head;
ListNode fast = head.next;

while (fast != null && fast.next != null) {
    mid = mid.next;
    fast = fast.next.next;
}

ListNode right = mid.next;
mid.next = null;

ListNode left = sortList(head);
right = sortList(right);

ListNode dummy = new ListNode(0);
ListNode current = dummy;

while (left != null && right != null) {
    if (left.val <= right.val) {
        current.next = left;
        left = left.next;
    } else {
        current.next = right;
        right = right.next;
    }

    current = current.next;
}

if (left != null) {
    current.next = left;
} else {
    current.next = right;
}

return dummy.next;
    }
}