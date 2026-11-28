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

        if(head == null) return null;
        if(head.next == null) return null;

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode startNode = dummy;
        ListNode endNode = dummy;
        int end=0;

        for(int i=0; i<=n; i++){
            if(endNode==null){
                return new ListNode();
            }
           endNode = endNode.next; 
           end++;    
        }

        while(endNode!=null){
            startNode = startNode.next;
            endNode = endNode.next;
        }

        startNode.next = startNode.next.next;
        return dummy.next;
    }
}
