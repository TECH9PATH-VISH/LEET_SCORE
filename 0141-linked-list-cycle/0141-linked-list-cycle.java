/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        if(head==null){
            return false;
        }
        if(head.next==head){
            return true;
        }
        if(head.next==null){
            return false;
        }
        ListNode pt=head;
        ListNode ptr=head.next;
        while(ptr!=null){
            try{
                ptr=ptr.next.next;
                pt=pt.next;
            }
            catch(NullPointerException e){
                return false;
            }
            if(pt==ptr){
                return true;
            }
        }
        return false;
    }
}