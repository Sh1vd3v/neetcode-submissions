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
    public ListNode mergeKLists(ListNode[] lists) {


        if (lists == null || lists.length == 0) {
            return null;
        }

        
        while(lists.length > 1){

            ArrayList<ListNode> res = new ArrayList<>();
            ListNode temp = null;
            for(int i = 0 ; i < lists.length ; i = i + 2){

                temp = merge(lists[i], i == lists.length - 1 ? null : lists[i+1]);
                res.add(temp);
            }
            lists = res.toArray(new ListNode[0]);

            System.out.println(lists.length);

        }

        return lists[0];
    
    }

    private ListNode merge(ListNode a, ListNode b){

        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;


        while(a!= null && b != null){
            if (a.val < b.val){
                temp.next = a;
                a = a.next;

            }
            else {
                temp.next = b;
                b = b.next;
            }
            temp = temp.next;
        }

        if(a != null){
            temp.next = a;
        }
        else 
            temp.next = b;

        return dummy.next;

    }
}
