package trees;


class Node{
    int data;
    Node left,right;
    public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
}
public class maxDepth{

    public int maxDepth1(Node root){
          if(root==null)return 0;
          int lh=maxDepth1(root.left);
          int rh=maxDepth1(root.right);
          return 1+Math.max(lh,rh);
    }
    public static void main(String[] args) {
         Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.right.left = new Node(4);
        root.right.right = new Node(5);
         root.right.left.left = new Node(6);

         maxDepth tree = new maxDepth();

          int depth = tree.maxDepth1(root);

          System.out.println("Maximum Depth:"+depth);
    }
    
}