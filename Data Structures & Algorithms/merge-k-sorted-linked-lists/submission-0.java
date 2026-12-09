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
        var pq = new PriorityQueue<ListNode>((l1, l2) -> l1.val - l2.val);

        var dummy = new ListNode(0);
        var curr = dummy;

        for(ListNode l : lists) {
            if(l!=null) pq.add(l);
        }

        while(!pq.isEmpty()) {
            var temp = pq.poll();
            curr.next = new ListNode(temp.val);
            curr = curr.next;
            temp = temp.next;
            if(temp!=null) pq.add(temp);
        }

        return dummy.next;
    }
}
