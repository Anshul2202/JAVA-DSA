// 206 - Reverse Linked List

import java.util.*;

// Definition for singly-linked list.
class ListNode206 {
    int val;
    ListNode206 next;
    ListNode206() {}
    ListNode206(int val) { this.val = val; }
    ListNode206(int val, ListNode206 next) { this.val = val; this.next = next; }
}

class Solution206 {
    public ListNode206 reverseList(ListNode206 head) {
        
        List<Integer> list = new ArrayList<>();
        ListNode206 temp = head;

        while(temp != null){
            list.add(temp.val);
            temp = temp.next;
        }

        int i = list.size() - 1;
        temp = head;
        while(temp != null){
            temp.val = list.get(i--);
            temp = temp.next;
        }

        return head;
    }
}