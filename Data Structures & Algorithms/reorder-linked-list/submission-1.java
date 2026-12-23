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
    public void reorderList(ListNode head) {
        
        ListNode slow = head, fast = head;

        while(fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode end = reverseList(slow.next);
        slow.next = null;
        ListNode curr= head;
        // while(curr != null){
        //     System.out.print(curr.val + "->");
        //     curr = curr.next;
        // }
        fast = head;
        ListNode dummy= new ListNode(), one, two ;

        while(fast != null && end != null){
            one = fast.next;
            two = end.next;
            dummy.next = fast;
            dummy.next.next = end;
            fast = one;
            end = two;
            dummy = dummy.next.next;
        }

        if(fast!=null){
            dummy.next  = fast;
        }

        head = dummy.next;

    }

    private ListNode reverseList(ListNode head){
        ListNode curr , prev , next;
        curr = head;
        prev = null;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
