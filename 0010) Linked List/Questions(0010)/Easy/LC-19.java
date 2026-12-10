// 19 - Remove Nth Node From End of List

// Definition for singly-linked list.
class ListNode19 {
     int val;
     ListNode19 next;
     ListNode19() {}
     ListNode19(int val) { this.val = val; }
     ListNode19(int val, ListNode19 next) { this.val = val; this.next = next; }
 }

class Solution19 {
    public ListNode19 removeNthFromEnd(ListNode19 head, int n) {

        if(head.next == null) return null;
        
        ListNode19 fast = head;

        for(int i = 1; i <= n; i++){
            fast = fast.next;
        }

        if(fast == null) return head.next;

        ListNode19 slow = head;

        while(fast.next != null){
            slow = slow.next;
            fast = fast.next;
        }

        slow.next = slow.next.next;

        return head;
    }
}