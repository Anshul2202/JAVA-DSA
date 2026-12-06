// Deletion in LL
class Node2{

  int data;
  Node2 next;

  Node2(int data, Node2 next) {
    this.data = data;
    this.next = next;
  }

  Node2(int data) {
    this.data = data;
    this.next = null;
  }
}

class sinlgeLL2{

  public static void PrintLL(Node2 head) {

    Node2 temp = head;

    while (temp != null) {
      System.out.print(temp.data + " ");
      temp = temp.next;
    }
    System.out.println();
  }

  public static Node2 convertArr2LL(int[] arr) {

    Node2 head = new Node2(arr[0]);
    Node2 mover = head;

    for (int i = 1; i < arr.length; i++) {
      Node2 temp = new Node2(arr[i]);
      mover.next = temp;
      mover = temp;
    }

    return head;
  }

  // Deletion of head
  public static Node2 DeleteHead(Node2 head) {

    head = head.next;
    return head;
  }

  // Deletion of tail
  public static Node2 DeleteTail(Node2 head) {

    Node2 temp = head;

    while (temp.next.next != null) {
      temp = temp.next;
    }

    temp.next = null;
    return head;
  }

  // Deletion of kth el
  public static Node2 DeleteKthEl(Node2 head, int k) {

    Node2 temp = head;
    Node2 prev = null;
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
  public static Node2 DeleteVal(Node2 head, int val) {

    Node2 temp = head;
    Node2 prev = null;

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

    Node2 head = convertArr2LL(arr);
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