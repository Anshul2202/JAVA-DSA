// 25 - Reverse Nodes in k-Group

// Definition for singly-linked list.
class ListNode25 {
     int val;
     ListNode25 next;
     ListNode25() {}
     ListNode25(int val) { this.val = val; }
     ListNode25(int val, ListNode25 next) { this.val = val; this.next = next; }
 }

class Solution25 {
    public ListNode25 rotateRight(ListNode25 head, int k) {

        if(head == null || head.next == null) return head;
        
        ListNode25 tail = head;
        int len = 1;

        while(tail.next != null){
            len++;
            tail = tail.next;
        }

        tail.next = head;
        k = k % len;

        ListNode25 temp = head;
        int cnt = len - k;

        while(cnt != 1){
            cnt--;
            temp = temp.next;
        }

        ListNode25 newHead = temp.next;
        temp.next = null;

        return newHead;
    }
}