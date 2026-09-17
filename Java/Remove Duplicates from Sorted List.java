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
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null) return null;
        if(head.next==null) return head;
        ListNode read=head;
        ListNode write=head.next;
        while(write!=null){
            if(read.val!=write.val){
                read.next=write;
                read=read.next;
            }
            write=write.next;
        }
        read.next=null;
        return head;
        
    }
}
