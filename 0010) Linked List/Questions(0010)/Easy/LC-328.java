// 328 - Odd Even Linked List

// Definition for singly-linked list.
 class ListNode328{
     int val;
     ListNode328 next;
     ListNode328() {}
     ListNode328(int val) { this.val = val; }
     ListNode328(int val, ListNode328 next) { this.val = val; this.next = next; }
 }

class Solution328 {
    public ListNode328 oddEvenList(ListNode328 head) {

        if(head == null || head.next == null) return head;
        
        ListNode328 odd = head;
        ListNode328 even = head.next;
        ListNode328 evenHead = even;

        while(even != null && even.next != null){

            odd.next = odd.next.next;
            even.next = even.next.next;

            odd = odd.next;
            even = even.next;
        }

        odd.next = evenHead;

        return head;
    }
}