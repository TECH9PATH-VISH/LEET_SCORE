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
    public ListNode partition(ListNode head, int x) {
        ListNode l1=new ListNode(0);
        ListNode low=l1;
        ListNode l2=new ListNode(0);
        ListNode high=l2;

        ListNode ptr= head;
        while(ptr!=null){
            if(ptr.val>=x){
                l1.next=new ListNode(ptr.val);
                l1=l1.next;
            }
            else{
                l2.next=new ListNode(ptr.val);
                l2=l2.next;
            }
            ptr=ptr.next;
        }
        l2.next=low.next;
        return high.next;
    }
}