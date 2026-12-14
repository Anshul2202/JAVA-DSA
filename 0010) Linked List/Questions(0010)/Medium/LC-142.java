// 142 - Linked List Cycle II

// Definition for singly-linked list.
class ListNode142 {
    int val;
    ListNode142 next;
    ListNode142(int x) {
        val = x;
        next = null;
    }
}

class Solution142 {
    public ListNode142 detectCycle(ListNode142 head) {
        
        ListNode142 fast = head;
        ListNode142 slow = head;

        while(fast != null && fast.next != null){

            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                slow = head;

                while(slow != fast){
                    slow = slow.next;
                    fast = fast.next;
                }

                return slow;
            }

        }

        return null;
    }

}