// 234 - Palindrome Linked List


// Definition for singly-linked list.
class ListNode234 {
    int val;
    ListNode234 next;
    ListNode234() {}
    ListNode234(int val) { this.val = val; }
    ListNode234(int val, ListNode234 next) { this.val = val; this.next = next; }
}

class Solution234 {
    public boolean isPalindrome(ListNode234 head) {

        if(head.next == null) return true;
        
        ListNode234 slow = head;
        ListNode234 fast = head.next.next;

        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }

        ListNode234 revHead = reverseList(slow.next);
        slow.next = revHead;

        ListNode234 temp1 = head, temp2 = revHead;

        while(temp1 != revHead){

            if(temp1.val != temp2.val) return false;

            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        return true;

    }

    public ListNode234 reverseList(ListNode234 head){

        ListNode234 temp = head;
        ListNode234 prev = null;

        while(temp != null){
            ListNode234 front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }

        return prev;
    }
}