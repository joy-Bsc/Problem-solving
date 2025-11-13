class Node{
    int val;
    Node next;
    Node(int x){
        val = x;
    }
}
public class DeleteNode {
    public void deleteNode(Node node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }
  public static void main(String[] args) {
      Node head = new Node(4);
      head.next = new Node(5);
      head.next.next = new Node(1);
      head.next.next.next = new Node(9);

      DeleteNode obj = new DeleteNode();
      new DeleteNode().deleteNode(head.next);
      System.out.println(head.val);
      System.out.println(head.next.val);
      System.out.println(head.next.next.val);


      }
  }



