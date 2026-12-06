// Deletion in DLL
class NodeDll2{

    int data;
    NodeDll2 next;
    NodeDll2 prev;

    NodeDll2(int data, NodeDll2 next, NodeDll2 prev){
        this.data = data;
        this.next = next;
        this.prev = prev;
    }

    NodeDll2(int data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

class doublyLL2 {

    public static void PrintDLL(NodeDll2 head){

        NodeDll2 temp = head;

        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static NodeDll2 convertArr2Dll(int[] arr){

        NodeDll2 head = new NodeDll2(arr[0]);
        NodeDll2 mover = head;

        for(int i = 1; i < arr.length; i++){
            NodeDll2 newNode = new NodeDll2(arr[i]);
            newNode.prev = mover;
            mover.next = newNode;

            mover = newNode;
        }

        return head;
    }

    // Deletion of Head
    public static NodeDll2 DeleteHead(NodeDll2 head){

        NodeDll2 temp = head;
        head = head.next;

        head.prev = null;
        temp.next = null;

        return head;
    }

    // Deletion of Tail
    public static NodeDll2 DeleteTail(NodeDll2 head){

        NodeDll2 temp = head;

        while(temp.next != null){
            temp = temp.next;
        }

        NodeDll2 prev = temp.prev;
        prev.next = null;
        temp.prev = null;
        
        return head;
    }

    // Deletion of Kth El
    public static NodeDll2 DeleteKthEl(NodeDll2 head, int k){

        NodeDll2 temp = head;
        int cnt = 0;

        while(temp != null){
            cnt++;

            if(cnt == k){
                NodeDll2 prevNode = temp.prev;
                prevNode.next = temp.next;
                temp.next.prev = prevNode;

                temp.prev = null;
                temp.next = null;

                break;
            }

            temp = temp.next;
        }

        return head;
    }

    // Deletion of Given Val
    public static NodeDll2 DeleteVal(NodeDll2 head, int val){

        NodeDll2 temp = head;
        int cnt = 0;

        while(temp != null){
            cnt++;

            if(temp.data == val){

                NodeDll2 prevNode = temp.prev;
                prevNode.next = temp.next;
                temp.next.prev = prevNode;

                temp.next = null;
                temp.prev = null;

                break;
            }

            temp = temp.next;
        }

        return head;
    }

    public static void main(String[] arr){

        int[] nums = {1 , 2, 3, 4, 5 ,6 ,7};

        NodeDll2 head = convertArr2Dll(nums);
        PrintDLL(head);

        head = DeleteHead(head);
        PrintDLL(head);

        head = DeleteTail(head);
        PrintDLL(head);

        head = DeleteKthEl(head, 4);
        PrintDLL(head);

        head = DeleteVal(head, 3);
        PrintDLL(head);
    }
}
