// 160 - Intersection of Two Linked Lists


// Definition for singly-linked list.
class ListNode160 {
    int val;
    ListNode160 next;
    ListNode160(int x) {
        val = x;
        next = null;
    }
}

class Solution160 {
    public ListNode160 getIntersectionNode(ListNode160 headA, ListNode160 headB) {
        
        if(headA == null || headB == null) return null;

        ListNode160 temp1 = headA, temp2 = headB;

        while(temp1 != temp2){

            temp1 = temp1.next;
            temp2 = temp2.next;

            if(temp1 == temp2) return temp1;

            if(temp1 == null) temp1 = headB;
            if(temp2 == null) temp2 = headA;
        }

        return temp1;
    }
}