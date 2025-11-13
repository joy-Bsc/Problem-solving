class Node1{
    int data;
    Node1 left;
    Node1 right;

    public Node1(int item){
        data = item;
        left = null ;
        right = null;
    }
}
public class BinaryTree2 {
    Node root;

    void inOrderTraversal(Node root){
        if (root== null){
            return;
        }
        inOrderTraversal(root.left);
        System.out.print(root.data+" ");
        inOrderTraversal(root.right);
    }

    void preOrderTraversal(Node root){
        if(root == null){
            return;
        }
        System.out.println(root.data);
        preOrderTraversal(root.left);
        preOrderTraversal(root.right);
    }

    void postOrderTraversal(Node root){
        if(root == null){
            return;
        }
        postOrderTraversal(root.left);
        postOrderTraversal(root.right);
        System.out.println(root.data);

    }

}
