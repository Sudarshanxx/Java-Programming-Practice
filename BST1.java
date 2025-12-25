import java.util.*;
public class BST1{
    static class Node{
    int data;
    Node left;
    Node right;
    public Node(int data){
        this.data=data;
    }
  }
public static Node insert(Node root , int val){
    if(root==null)
{
    root=new Node (val);
    return root;
}
if(root.data>val){
    // left subtree 
    root.left= insert(root.left,  val);

}else{
    // right subtree
    root.right= insert(root.right, val);

}
return root;



} 



public static Node delete (Node root, int val){
    if(root.data<val){
        root.right=delete(root.right, val);
        else  (root.data>val){
            root.left=delete(root.left, val);
        }
     
     else{
        //void
        //CAsse leaf node
        if(root.left== null && root.right==null){
            return null;
        }
        //Case 2-- single child
        if(root.left==null){
            return root.right;
        }
        else if(root.right==null){
            return root.left;
        }
        //Case 3 b oth children
        Node Is= FindInorderSuccesor(root.right);
          root.data=IS.data;
          root.right=delete (root.right, IS.data);
     }
    
     return root;
    }
    }
public static Node FindInorderSuccesor(Node root){
    while(root.left!=null){
        root=root.left;

    }
    return root;

}
    public static void main(String args[]){
        int values[]={8,5,3,1,4,6,1,0,11,14};
        Node root=null;
        for(int i=0; i<values.length; i++){
            root=insert(root,values[i]);

        }
   
     root=delete(root, 10);
     System.out.println();
     inorder(root);
    }
}