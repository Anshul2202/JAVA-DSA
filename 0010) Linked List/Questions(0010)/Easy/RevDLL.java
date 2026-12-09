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
class RevDLL{

   public static NodeDll4 convertArr2DLL(int[] arr){

    NodeDll4 head = new NodeDll4(arr[0]);
    NodeDll4 mover = head;

    for(int i = 1; i < arr.length; i++){
      NodeDll4 newNodeDll4 = new NodeDll4(arr[i], null, mover);
      mover.next = newNodeDll4;

      mover = newNodeDll4;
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

  public static NodeDll4 revDLL(NodeDll4 head){
    NodeDll4 currentNodeDll4 = head;
    NodeDll4 temp = null;

    while(currentNodeDll4 != null){
      temp = currentNodeDll4.prev;
      currentNodeDll4.prev = currentNodeDll4.next;
      currentNodeDll4.next = temp;

      currentNodeDll4 = currentNodeDll4.prev;
    }

    return temp.prev;
  }


  public static void main(String[] arr){
    int[] nums = {1, 2, 3, 4, 5, 6 ,7, 8, 9};

    NodeDll4 head = convertArr2DLL(nums);
    PrintDLL(head);

    head = revDLL(head);
    PrintDLL(head);
  }
}