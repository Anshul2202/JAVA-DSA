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
        
        int len1 = 0, len2 = 0;
        ListNode160 temp1 = headA, temp2 = headB;

        while(temp1 != null){
            len1++;
            temp1 = temp1.next;
        }
        while(temp2 != null){
            len2++;
            temp2 = temp2.next;
        }

        int diff = 0;
        if(len1 > len2){
            diff = len1 - len2;
            temp1 = headA;
            temp2 = headB;

            for(int i = 0; i < diff; i++) temp1 = temp1.next;
        }
        else{
            diff = len2 - len1;
            temp2 = headB;
            temp1 = headA;

            for(int i = 0; i < diff; i++) temp2 = temp2.next;
        }

        while(temp1 != null){

            if(temp1 == temp2) return temp1;

            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        return null;
    }
}