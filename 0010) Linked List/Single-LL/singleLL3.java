// Insertion in LL

class Node{

  int data;
  Node next;

  Node(int data, Node next){
    this.data = data;
    this.next = next;
  }

  Node(int data){
    this.data = data;
    this.next = null;
  }
}

class singleLL3{

  public static void PrintLL(Node head){

        Node temp = head;

        while(temp != null) {
          System.out.print(temp.data + " ");
          temp = temp.next;
        }
        System.out.println();
    }

    public static Node convertArr2LL(int[] arr){

      Node head = new Node(arr[0]);
      Node mover = head;

      for(int i = 1; i < arr.length; i++){
        Node temp = new Node(arr[i]);
        mover.next = temp;
        mover = temp;
      }

      return head;
    }

    // Insertion of head
    public static Node insertHead(Node head, int val){
      Node newHead = new Node(val, head);
      return newHead;
    }

    // Insertion of tail
    public static Node insertTail(Node head, int val){
      
      Node temp = head;

      while(temp.next != null){
        temp = temp.next;
      }

      Node newTail = new Node(val);
      temp.next = newTail;

      return head;
    }

    // Insertion At kth Position
    public static Node insertAtK(Node head, int k, int val){

      Node temp = head;
      Node prev = null;
      int cnt = 0;

      while(temp != null){

        cnt++;

        if(cnt == k){
          Node newNode = new Node(val, temp);
          prev.next = newNode;
          break;
        }

        prev = temp;
        temp = temp.next;
      }

      return head;
    }

    // Insertion Before val
    public static Node insertBeforeVal(Node head, int el, int val){

      Node temp = head;
      Node prev = null;

      while(temp != null){

        if(temp.data == val){
          Node newNode = new Node(el, temp);
          prev.next = newNode;
          break;
        }

        prev = temp;
        temp = temp.next;
      }

      return head;
    }

    public static void main(String[] args) {

      int[] arr = {1, 2, 3, 4, 5, 6};

      Node head = convertArr2LL(arr);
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