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
    public int len(ListNode head){
        if(head==null){
            return 0;
        }
        ListNode ptr=head;
        int n=0;
        while(ptr!=null){
            ptr=ptr.next;
            n++;
        }
        return n;
    }
    public ListNode swapNodes(ListNode head, int k) {
        int n=len(head);
        int end=0;
        end=n - k + 1;
        ListNode ptr=head;
        ListNode pt=head;
        for(int i=1;i<=n;i++){
            if(i<k){
                ptr=ptr.next;
            }
            if(i<end){
                pt=pt.next;
            }
        }
        int temp=ptr.val;
        ptr.val=pt.val;
        pt.val=temp;
        return head;

        }
    }
