// 2095 - Delete the Middle Node of a Linked List


// Definition for singly-linked list.
class ListNode2095 {
     int val;
     ListNode2095 next;
     ListNode2095() {}
     ListNode2095(int val) { this.val = val; }
     ListNode2095(int val, ListNode2095 next) { this.val = val; this.next = next; }
 }

class Solution2095 {
    public ListNode2095 deleteMiddle(ListNode2095 head) {

        if(head.next == null) return null;
        
        ListNode2095 slow = head;
        ListNode2095 fast = head.next.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        slow.next = slow.next.next;

        return head;
    }
}