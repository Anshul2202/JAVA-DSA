// Insertion in DLL
class NodeDll3{

    int data;
    NodeDll3 next;
    NodeDll3 prev;

    NodeDll3(int data, NodeDll3 next, NodeDll3 prev){
        this.data = data;
        this.next = next;
        this.prev = prev;
    }

    NodeDll3(int data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

class doublyLL3 {

    public static NodeDll3 ConvertArr2DLL(int[] arr){

        NodeDll3 head = new NodeDll3(arr[0]);
        NodeDll3 mover = head;

        for(int i = 1; i < arr.length; i++){
            NodeDll3 newNodeDll3 = new NodeDll3(arr[i], null, mover);
            mover.next = newNodeDll3;

            mover = newNodeDll3;
        }

        return head;
    }

    public static void PrintDLL(NodeDll3 head){

        NodeDll3 temp = head;

        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Insertion of head
    public static NodeDll3 InsertHead(NodeDll3 head, int val){

        NodeDll3 newHead = new NodeDll3(val, head, null);
        head.prev = newHead;

        return newHead;
    }

    // Insertion of Tail
    public static NodeDll3 InsertTail(NodeDll3 head, int val){

        NodeDll3 temp = head;

        while(temp.next != null){
            temp = temp.next;
        }

        NodeDll3 newTail = new NodeDll3(val, null, temp);
        temp.next = newTail;

        return head;
    }

    // Insertion At kth position
    public static NodeDll3 InsertKthNode(NodeDll3 head, int val, int k){

        NodeDll3 temp = head;
        int cnt = 0;

        while(temp != null){
            cnt++;

            if(cnt == k) break;

            temp = temp.next;
        }

        NodeDll3 prevNodeDll3 = temp.prev;
        NodeDll3 newNodeDll3 = new NodeDll3(val, temp, prevNodeDll3);
        prevNodeDll3.next = newNodeDll3;
        temp.prev = newNodeDll3;

        return head;
    }

    // Insertion before given val
    public static NodeDll3 InsertVal(NodeDll3 head, int val, int el){

        NodeDll3 temp = head;

        while(temp != null){

            if(temp.data == el) break;
            temp = temp.next;
        }

        NodeDll3 prevNodeDll3 = temp.prev;
        NodeDll3 newNodeDll3 = new NodeDll3(val, temp, prevNodeDll3);
        prevNodeDll3.next = newNodeDll3;
        temp.prev = newNodeDll3;

        return head;
    }

    public static void main(String[] arr){

        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8};

        NodeDll3 head = ConvertArr2DLL(nums);
        PrintDLL(head);

        head = InsertHead(head, 0);
        PrintDLL(head);

        head = InsertTail(head, 9);
        PrintDLL(head);

        head = InsertKthNode(head, 12, 3);
        PrintDLL(head);

        head = InsertVal(head, 14, 4);
        PrintDLL(head);
    }
}
