package recursion;
import java.util.Scanner;

public class a {
    public static void makenode(Node root,Scanner sc){

        System.out.println("do you want to enter left node of "+root.value);
        if(sc.nextBoolean()){
            root.left=new Node(sc.nextInt());
            makenode(root.left,sc);
        }
        System.out.println("do you want to enter right node of "+root.value);
        if(sc.nextBoolean()){
            root.right=new Node(sc.nextInt());
            makenode(root.right,sc);
        }


    }
  public static void preorder(Node root){
      System.out.print(root.value+",");
      if(root.left!=null){
          preorder(root.left);
      }
      if(root.right!=null){
          preorder(root.right);
      }
  }
  public static void postorder(Node root){
      if(root.left!=null){
          postorder(root.left);
      }
      if(root.right!=null){
          postorder(root.right);
      }
      System.out.print(root.value+",");
  }
  public static void inorder(Node root){
      if(root.left!=null){
          inorder(root.left);
      }
      System.out.print(root.value+",");
      if(root.right!=null){
          inorder(root.right);
      }
  }
  public static void display(Node root,String space){
    if(root==null){
        return;
    }
    System.out.println(space+root.value);
    display(root.left,space+"------->\t");
    display(root.right,space+"|------>\t");
  }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the values in tree(root)");
        Node root=new Node(sc.nextInt());
        makenode(root,sc);
        System.out.println("preorder");
        preorder(root);

        System.out.println("postorder");
        postorder(root);
        System.out.println("inorder");
        inorder(root);
        System.out.println("display");
        display(root," ");
        sc.close();

        
    }

    
}
 class Node{
         int value;
         Node left ;
         Node right;
        public Node(int value){
            this.value = value;
            left=null;
            right=null;
        }

    }
