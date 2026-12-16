// 61 - Rotate List


// Definition for singly-linked list.
class ListNode61 {
    int val;
    ListNode61 next;
    ListNode61() {}
    ListNode61(int val) { this.val = val; }
    ListNode61(int val, ListNode61 next) { this.val = val; this.next = next; }
}

class Solution61 {
    public ListNode61 rotateRight(ListNode61 head, int k) {

        if(head == null || head.next == null) return head;
        
        ListNode61 tail = head;
        int len = 1;

        while(tail.next != null){
            len++;
            tail = tail.next;
        }

        tail.next = head;
        k = k % len;

        ListNode61 temp = head;
        int cnt = len - k;

        while(cnt != 1){
            cnt--;
            temp = temp.next;
        }

        ListNode61 newHead = temp.next;
        temp.next = null;

        return newHead;
    }
}