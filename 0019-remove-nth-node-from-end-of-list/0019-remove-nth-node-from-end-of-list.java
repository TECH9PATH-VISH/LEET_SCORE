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
    static int len(ListNode head){
        ListNode a=head;
        int c=0;
        while(a!=null){
            c++;
            a=a.next;
        }
        return c;
    }
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int x=len(head);
        if(x==n){
            return head.next;
        }
        n=x-n-1;
        if(x==1){
            return null;
        }
        ListNode ptr=head;
        for(int i=0;i<n;i++){
            ptr=ptr.next;
        }
        ptr.next=ptr.next.next;
        return head;
        
    }
}