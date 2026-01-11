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
public class diameterTree{
      int Max=0;
    public int diameterTree1(Node root){
        maxDepth1(root);
        return Max;
    }

    public int maxDepth1(Node root){
          if(root==null)return 0;
          int lh=maxDepth1(root.left);
          int rh=maxDepth1(root.right);
          Max=Math.max(Max,lh+rh);
        
          return 1+Math.max(lh,rh);
    }
    public static void main(String[] args) {
         Node root = new Node(1);
         root.left=new Node(2);
          root.right=new Node(3);
         root.left.left=new Node(4);
          root.left.right=new Node(5);
           root.right=new Node(3);
         diameterTree tree = new diameterTree();

          //int depth = tree.maxDepth1(root);
          int diameter = tree.diameterTree1(root);

         // System.out.println("Maximum Depth:"+depth);
            System.out.println("Diameter of Tree: " + diameter);
    }
    
}