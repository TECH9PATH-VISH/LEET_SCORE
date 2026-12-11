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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode ptr=list1;
        ListNode pt=list1;
        int i=1;
        while(i<a || i<=b){
            if(i<(a)){
                ptr=ptr.next;
            }
            if(i<=(b+1)){
                pt=pt.next;
            }
            i++;
        }
        ptr.next=list2;
        while(ptr.next!=null){
            ptr=ptr.next;
        }
        ptr.next=pt.next;
        return list1;
    }
}