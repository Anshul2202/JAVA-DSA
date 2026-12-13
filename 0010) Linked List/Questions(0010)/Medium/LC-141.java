// 141 - Linked List Cycle

// Definition for singly-linked list.
class ListNode141 {
    int val;
    ListNode141 next;
    ListNode141(int x) {
        val = x;
        next = null;
    }
}

class Solution141 {
    public boolean hasCycle(ListNode141 head) {

        if(head == null || head.next == null) return false;
        
        ListNode141 slow = head;
        ListNode141 fast = head;

        while(fast != null && fast.next != null){

            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast) return true;
        }

        return false;
    }
}