// 148 - Sort List

// Definition for singly-linked list.
class ListNode148 {
     int val;
     ListNode148 next;
     ListNode148() {}
     ListNode148(int val) { this.val = val; }
     ListNode148(int val, ListNode148 next) { this.val = val; this.next = next; }
 }

class Solution148 {
    public ListNode148 sortList(ListNode148 head) {
        return mergeSort(head);
    }

    public ListNode148 mergeSort(ListNode148 head){

        if(head == null || head.next == null) return head;

        ListNode148 middle = getMiddleNode(head);
        ListNode148 leftHead = head, rightHead = middle.next;
        middle.next = null;

        ListNode148 newHead1 = mergeSort(leftHead);
        ListNode148 newHead2 = mergeSort(rightHead);

        return mergeList(newHead1, newHead2);
    }

    public ListNode148 mergeList(ListNode148 list1, ListNode148 list2){

        ListNode148 dummyNode = new ListNode148();
        ListNode148 current = dummyNode;
        ListNode148 temp1 = list1, temp2 = list2;

        while(temp1 != null && temp2 != null){

            if(temp1.val < temp2.val){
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

    public ListNode148 getMiddleNode(ListNode148 head){

        ListNode148 slow = head, fast = head.next.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }
}