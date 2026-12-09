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
    public ListNode detectCycle(ListNode head) {
        if(head==null){
            return null;
        }
        if(head.next==head){
            return head;
        }
        if(head.next==null){
            return null;
        }
        ListNode pt=head;
        ListNode ptr=head;
        while(ptr!=null){
            try{
                ptr=ptr.next.next;
                pt=pt.next;
            }
            catch(NullPointerException e){
                return null;
            }
            if(pt==ptr){
                break;
            }
        }
        ptr=head;
        
        while(ptr!=pt){
            try{
                ptr=ptr.next;
                pt=pt.next;
            }
            catch(NullPointerException e){
                return null;
            }
        }
        return pt;
    }
}