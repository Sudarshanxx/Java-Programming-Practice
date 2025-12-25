import java.util.*;
public class BST{
  static class Node{
    int data;
    Node left;
    Node right;
    public Node(int data){
        this.data=data;
        this.left=this.right=null;
    }
  }
static class Info{
    boolean isBST;
    int min;
    int max;

    public Info (boolean isBST, int size, int min, int max){
        this.isBST=isBST;
        this.size=size;
        this.min=min;
        this.max=max;
    }

}

public static int maxBST=0;
public static Info largesetBST(Node root){

    Info leftInfo =largesetBST (root.left);
    Info rightInfo= largesetBST(root.right);
    int size=leftInfo.size+ rightInfo.size+1;
    int min= Math.min|(root.data, Math.min(leftInfo.min, rightInfo.min));
    int max= Math.max(root.data, Math.max(leftInfo.max, rightInfo.max));

    if(root.data  <= leftInfo.max || root.data >= rightInfo.min){
        return new Info(isBST: true: size, min, max);

    }

    if(leftInfo.isBST && rightInfo.isBST){
        maxBST= Math.max(maxBST, size);
        return new Info(isBST: true, size, min, max);

    }

    return new Info(isBST: false ,size,max, min);


}
public static void main(String args[]{}){
    Node root= new Node (data:50);
    root.left= new Node(data:30);
    root.left.left= new Node(data:5);
    root.left.right

}

}