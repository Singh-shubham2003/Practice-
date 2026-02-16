package BInaryTree;
import java.util.*;
class Node{
    int data;
    Node left;
    Node right;

    public Node(int key){
        data=key;
        left=null;
        right=null;
    }
}

class Solution{
    public Node createBinaryTree(){
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.right.left=new Node(4);
        return root;
    }

    public void inorder(Node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);

    }

}


public class Basic {
    public static void main(String[] args) {
        Solution solution=new Solution();
        Node root=solution.createBinaryTree();
        System.out.println("Inorder Traversal:");
        solution.inorder(root);

    }
}
