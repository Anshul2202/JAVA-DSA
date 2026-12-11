// 206 - Reverse Linked List

// Definition for singly-linked list.
class ListNode206 {
    int val;
    ListNode206 next;
    ListNode206() {}
    ListNode206(int val) { this.val = val; }
    ListNode206(int val, ListNode206 next) { this.val = val; this.next = next; }
}

class Solution206 {

    // Iterative Approach
    public ListNode206 reverseList(ListNode206 head) {
        
        ListNode206 prev = null;
        ListNode206 temp = head;

        while(temp != null){
            ListNode206 front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }

        return prev;
    }

    // Recursive Approach
    public ListNode206 reverseList2(ListNode206 head) {
        
        if(head == null || head.next == null) return head;

        ListNode206 newHead = reverseList(head.next);

        ListNode206 front = head.next;
        front.next = head;
        head.next = null;

        return newHead;
    }
}