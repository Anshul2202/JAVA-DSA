class RevDLL {

    public static NodeDll revDLL(NodeDll head){

        NodeDll current = head;
        NodeDll temp = null;

        while(current != null){

            temp = current.prev;
            current.prev = current.next;
            current.next = temp;

            current = current.prev;
        }

        return temp.prev;
    }

    public static NodeDll convertArr2DLL(int[] arr){

        NodeDll head = new NodeDll(arr[0]);
        NodeDll mover = head;

        for(int i = 1; i < arr.length; i++){

            NodeDll newNode = new NodeDll(arr[i]);
            newNode.prev = mover;
            mover.next = newNode;

            mover = newNode;
        }

        return head;
    }

    public static void PrintDLL(NodeDll head){

        NodeDll temp = head;

        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] arr){

        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        NodeDll head = convertArr2DLL(nums);
        PrintDLL(head);

        head = revDLL(head);
        PrintDLL(head);
    }
}
