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
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode odd = new ListNode(0);
        ListNode o = odd;
        ListNode even = new ListNode(0);
        ListNode e = even;
        ListNode ptr = head;
        int i=1;
        while (ptr != null) {
            if(i<2){
                odd.next = new ListNode(ptr.val);
                odd = odd.next;
            }
            else if (i% 2 == 0) {
                even.next = new ListNode(ptr.val);
                even = even.next;
            } else {
                odd.next = new ListNode(ptr.val);
                odd = odd.next;
            }
            ptr = ptr.next;
            i++;
        }
        ptr = o;
        while (ptr.next != null) {
            ptr=ptr.next;
        }
        ptr.next=e.next;
        return o.next;
    }
}