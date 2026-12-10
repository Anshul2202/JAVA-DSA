// Sort LL of 0's 1's & 2's

class NodeSortLL{
    int data;
    NodeSortLL next;

    NodeSortLL(){};

    NodeSortLL(int data, NodeSortLL next){
      this.data = data;
      this.next = next;
    }

    NodeSortLL(int data){
      this.data = data;
      this.next = null;
    }
}



public class SortLL{

  public static NodeSortLL convertArr2LL(int[] arr){

      NodeSortLL head = new NodeSortLL(arr[0]);
      NodeSortLL mover = head;

      for(int i = 1; i < arr.length; i++){
        NodeSortLL temp = new NodeSortLL(arr[i]);
        mover.next = temp;
        mover = temp;
      }

      return head;
    }

  public static NodeSortLL sortLL(NodeSortLL head){

    NodeSortLL dummy0 = new NodeSortLL();
    NodeSortLL current0 = dummy0;

    NodeSortLL dummy1 = new NodeSortLL();
    NodeSortLL current1 = dummy1;

    NodeSortLL dummy2 = new NodeSortLL();
    NodeSortLL current2 = dummy2;

    NodeSortLL temp = head;

    while(temp != null){
      
      if(temp.data == 0){
        current0.next = temp;
        current0 = current0.next;
        temp = temp.next;
        current0.next = null;
      }
      else if(temp.data == 1){
        current1.next = temp;
        current1 = current1.next;
        temp = temp.next;
        current1.next = null;
      }
      else{
        current2.next = temp;
        current2 = current2.next;
        temp = temp.next;
        current2.next = null;
      }
    }

    current0.next = dummy1.next;
    current1.next = dummy2.next;

    return dummy0.next;

  }

  public static void PrintLL(NodeSortLL head){

    NodeSortLL temp = head;

    while(temp != null){
      System.out.print(temp.data + " ");
      temp = temp.next;
    }
    System.out.println();

  }

    public static void main(String[] args) {
      
      int[] nums = {1, 0 , 2, 1 , 0 , 1 , 0 , 2, 0 , 1};
      
      NodeSortLL head = convertArr2LL(nums);
      PrintLL(head);

      head = sortLL(head);
      PrintLL(head);
    }
}