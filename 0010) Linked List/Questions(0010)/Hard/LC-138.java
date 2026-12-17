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
        
        HashMap<Node138, Node138> map = new HashMap<>();
        Node138 temp = head;

        while(temp != null){
            Node138 Node138 = new Node138(temp.val);
            map.put(temp, Node138);
            temp = temp.next;
        }

        temp = head;
        while(temp != null){
            map.get(temp).next = map.get(temp.next);
            map.get(temp).random = map.get(temp.random);
            temp = temp.next;
        }

        return map.get(head);
    }
}