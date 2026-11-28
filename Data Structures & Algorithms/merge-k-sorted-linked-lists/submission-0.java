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

        if(lists == null || lists.length == 0) return null;

        PriorityQueue<ListNode> pq = new PriorityQueue<ListNode>(lists.length, (a,b) -> a.val - b.val);
        ListNode result = new ListNode(0);
        ListNode temp = result;





        for(int i=0; i<lists.length; i++){
            pq.add(lists[i]);
        }

        while(!pq.isEmpty()){
            ListNode curr = pq.poll();
            result.next = curr;
            result = result.next;
            if(curr.next!=null){
             pq.add(curr.next);
            }
        }
        return temp.next;
    }

}
