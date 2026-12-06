// Insertion in LL

class Node3{

  int data;
  Node3 next;

  Node3(int data, Node3 next){
    this.data = data;
    this.next = next;
  }

  Node3(int data){
    this.data = data;
    this.next = null;
  }
}

class singleLL3{

  public static void PrintLL(Node3 head){

        Node3 temp = head;

        while(temp != null) {
          System.out.print(temp.data + " ");
          temp = temp.next;
        }
        System.out.println();
    }

    public static Node3 convertArr2LL(int[] arr){

      Node3 head = new Node3(arr[0]);
      Node3 mover = head;

      for(int i = 1; i < arr.length; i++){
        Node3 temp = new Node3(arr[i]);
        mover.next = temp;
        mover = temp;
      }

      return head;
    }

    // Insertion of head
    public static Node3 insertHead(Node3 head, int val){
      Node3 newHead = new Node3(val, head);
      return newHead;
    }

    // Insertion of tail
    public static Node3 insertTail(Node3 head, int val){
      
      Node3 temp = head;

      while(temp.next != null){
        temp = temp.next;
      }

      Node3 newTail = new Node3(val);
      temp.next = newTail;

      return head;
    }

    // Insertion At kth Position
    public static Node3 insertAtK(Node3 head, int k, int val){

      Node3 temp = head;
      Node3 prev = null;
      int cnt = 0;

      while(temp != null){

        cnt++;

        if(cnt == k){
          Node3 newNode3 = new Node3(val, temp);
          prev.next = newNode3;
          break;
        }

        prev = temp;
        temp = temp.next;
      }

      return head;
    }

    // Insertion Before val
    public static Node3 insertBeforeVal(Node3 head, int el, int val){

      Node3 temp = head;
      Node3 prev = null;

      while(temp != null){

        if(temp.data == val){
          Node3 newNode3 = new Node3(el, temp);
          prev.next = newNode3;
          break;
        }

        prev = temp;
        temp = temp.next;
      }

      return head;
    }

    public static void main(String[] args) {

      int[] arr = {1, 2, 3, 4, 5, 6};

      Node3 head = convertArr2LL(arr);
      PrintLL(head);

      head = insertHead(head, 0);
      PrintLL(head);

      head = insertTail(head, 7);
      PrintLL(head);

      head = insertAtK(head, 3, 9);
      PrintLL(head);

      head = insertBeforeVal(head, 10, 7);
      PrintLL(head);
    }


}