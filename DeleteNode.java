 class Nodes{
    int data;
    Nodes next;
    Nodes(int d){
        data = d;

    }

}

public class DeleteNode {
    public static void deleteNode(Nodes node){
        if(node.next == null || node == null){
            return;
        }
        node.data = node.next.data;
        node.next = node.next.next;
    }

    public static void main(String[] args) {
        Nodes head = new Nodes(4);
        head.next = new Nodes(5);
        head.next.next = new Nodes(1);
        head.next.next.next = new Nodes(9);

        deleteNode(head.next); // Deletes node with value 5

        // Print modified list: Expected Output [4, 1, 9]
        Nodes current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

}


