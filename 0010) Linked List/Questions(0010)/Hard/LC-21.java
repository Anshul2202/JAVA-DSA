// 21 - Merge Two Sorted Lists

// Definition for singly-linked list.
class ListNode21 {
    int val;
    ListNode21 next;
    ListNode21() {}
    ListNode21(int val) { this.val = val; }
    ListNode21(int val, ListNode21 next) { this.val = val; this.next = next; }
}

class Solution21 {
    public ListNode21 mergeTwoLists(ListNode21 list1, ListNode21 list2) {
        
        ListNode21 temp1 = list1, temp2 = list2;
        ListNode21 dummyNode = new ListNode21();
        ListNode21 current = dummyNode;

        while(temp1 != null & temp2 != null){

            if(temp1.val <= temp2.val){
                current.next = temp1;
                temp1 = temp1.next;
                current = current.next;
            }
            else{
                current.next = temp2;
                temp2 = temp2.next;
                current = current.next;
            }
        }

        if(temp1 != null) current.next = temp1;
        if(temp2 != null) current.next = temp2;

        return dummyNode.next;
    }
}