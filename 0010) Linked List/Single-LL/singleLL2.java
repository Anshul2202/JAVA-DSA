// Deletion in LL
class Node{

  int data;
  Node next;

  Node(int data, Node next) {
    this.data = data;
    this.next = next;
  }

  Node(int data) {
    this.data = data;
    this.next = null;
  }
}

class sinlgeLL2{

  public static void PrintLL(Node head) {

    Node temp = head;

    while (temp != null) {
      System.out.print(temp.data + " ");
      temp = temp.next;
    }
    System.out.println();
  }

  public static Node convertArr2LL(int[] arr) {

    Node head = new Node(arr[0]);
    Node mover = head;

    for (int i = 1; i < arr.length; i++) {
      Node temp = new Node(arr[i]);
      mover.next = temp;
      mover = temp;
    }

    return head;
  }

  // Deletion of head
  public static Node DeleteHead(Node head) {

    head = head.next;
    return head;
  }

  // Deletion of tail
  public static Node DeleteTail(Node head) {

    Node temp = head;

    while (temp.next.next != null) {
      temp = temp.next;
    }

    temp.next = null;
    return head;
  }

  // Deletion of kth el
  public static Node DeleteKthEl(Node head, int k) {

    Node temp = head;
    Node prev = null;
    int cnt = 0;

    while (temp != null) {

      cnt++;

      if (cnt == k) {
        prev.next = temp.next;
        break;
      }

      prev = temp;
      temp = temp.next;
    }

    return head;
  }

  // Deletion of given val
  public static Node DeleteVal(Node head, int val) {

    Node temp = head;
    Node prev = null;

    while (temp != null) {

      if (temp.data == val) {
        prev.next = temp.next;
        break;
      }

      prev = temp;
      temp = temp.next;
    }

    return head;
  }

  public static void main(String[] args) {

    int[] arr = { 1, 2, 3, 4, 5, 6 };

    Node head = convertArr2LL(arr);
    PrintLL(head);

    head = DeleteHead(head);
    PrintLL(head);

    head = DeleteTail(head);
    PrintLL(head);

    head = DeleteKthEl(head, 2);
    PrintLL(head);

    head = DeleteVal(head, 4);
    PrintLL(head);
  }
}