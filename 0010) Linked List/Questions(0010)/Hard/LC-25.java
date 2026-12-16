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
    public ListNode25 reverseKGroup(ListNode25 head, int k) {
        
        ListNode25 temp = head, front = null, prev = null;

        while(temp != null){

            ListNode25 kthNode = getKthNode25(temp , k);

            if(kthNode == null){
                if(prev != null) prev.next = temp;
                break;
            }

            front = kthNode.next;
            kthNode.next = null;

            reverseLL25(temp);

            if(temp == head) head = kthNode;
            else{
                prev.next = kthNode;
            }

            prev = temp;
            temp = front;
        }

        return head;
    }


    public ListNode25 getKthNode25(ListNode25 head, int k){

        ListNode25 temp = head;

        while(temp != null){
            k--;
            temp = temp.next;

            if(k == 1) return temp;
        }

        return null;
    }


    public ListNode25 reverseLL25(ListNode25 head){

        ListNode25 temp = head, prev = null;

        while(temp != null){
            ListNode25 front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }

        return prev;
    }
}