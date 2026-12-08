class NodeDll4{

    int data;
    NodeDll4 next;
    NodeDll4 prev;

    NodeDll4(int data, NodeDll4 next, NodeDll4 prev){
        this.data = data;
        this.next = next;
        this.prev = prev;
    }

    NodeDll4(int data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}


class RevDLL {

    public static NodeDll4 revDLL(NodeDll4 head){

        NodeDll4 current = head;
        NodeDll4 temp = null;

        while(current != null){

            temp = current.prev;
            current.prev = current.next;
            current.next = temp;

            current = current.prev;
        }

        return temp.prev;
    }

    public static NodeDll4 convertArr2DLL(int[] arr){

        NodeDll4 head = new NodeDll4(arr[0]);
        NodeDll4 mover = head;

        for(int i = 1; i < arr.length; i++){

            NodeDll4 newNode = new NodeDll4(arr[i]);
            newNode.prev = mover;
            mover.next = newNode;

            mover = newNode;
        }

        return head;
    }

    public static void PrintDLL(NodeDll4 head){

        NodeDll4 temp = head;

        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] arr){

        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        NodeDll4 head = convertArr2DLL(nums);
        PrintDLL(head);

        head = revDLL(head);
        PrintDLL(head);
    }
}
