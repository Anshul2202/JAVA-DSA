// 138 - Copy List with Random Pointer

// Definition for a Node138.
class Node138 {
    int val;
    Node138 next;
    Node138 random;

    public Node138(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}


class Solution138 {
    public Node138 copyRandomList(Node138 head) {

        if(head == null) return head;
        
        Node138 temp = head;

        while(temp != null){
            Node138 Node138 = new Node138(temp.val);
            Node138.next = temp.next;
            temp.next = Node138;
            temp = temp.next.next;
        }

        temp = head;
        while(temp != null){
            if(temp.random == null){
                temp.next.random = null;
            }
            else{
                temp.next.random = temp.random.next;
            }
            temp = temp.next.next;
        }

        temp = head;
        Node138 copyHead = head.next;
        while(temp.next.next != null){
            Node138 copy = temp.next;
            temp.next = temp.next.next;
            copy.next = copy.next.next;
            temp = temp.next;
        }
        temp.next = null;

        return copyHead;
    }
}