// Doubly LL
class NodeDll{

    int data;
    NodeDll next;
    NodeDll prev;

    NodeDll(int data, NodeDll next, NodeDll prev){
        this.data = data;
        this.next = next;
        this.prev = prev;
    }

    NodeDll(int data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

class doublyLL {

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

    public static void main(String[] args){

        int[] arr = {1 , 2 , 3, 4, 5 ,6 ,7};

        NodeDll head = convertArr2DLL(arr);
        PrintDLL(head);

    }
}
