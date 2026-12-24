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

        ListNode prev= null, slow = head, fast = head;
        
        if (head == null) return null;
        
        while(n != 1){
            fast = fast.next;
            n--;
        }

        System.out.println(fast.val);

        while( fast.next!= null){
            prev = slow;
            fast = fast.next;
            slow = slow.next;
        }
        if (slow == head) return head.next;
        prev.next = slow.next;

        return head;

    }
}
