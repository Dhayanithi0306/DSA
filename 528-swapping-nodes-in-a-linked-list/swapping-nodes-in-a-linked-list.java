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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode fast = dummy;
        ListNode slow = dummy;
        for(int i=0;i<k;i++){
            fast = fast.next;
        }
        ListNode swap = fast;
        while(fast.next != null){
            fast = fast.next;
            slow = slow.next; 
        }
        int temp = slow.next.val;
        slow.next.val = swap.val;
        swap.val = temp;
        return dummy.next;
    }
}