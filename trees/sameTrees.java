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

public class sameTrees {
    

public boolean identicalTrees(Node root,Node root1){
    if(root==null && root1==null){
        return true;
    }

    if(root==null || root1==null){
        return false;
    }
    return (root.data==root1.data) && identicalTrees(root.left, root1.left) && identicalTrees(root.right, root1.right);
}
    public static void main(String[] args) {
        Node root=new Node(1);
         root.left=new Node(2);
         root.right=new Node(3);
         root.right.left=new Node(4);
         root.right.right=new Node(5);

        Node root1=new Node(1);
         root1.left=new Node(2);
         root1.right=new Node(3);
         root1.right.left=new Node(4);
         root1.right.right=new Node(5);
        sameTrees tree=new sameTrees();
        boolean result= tree.identicalTrees(root,root1);
        System.out.println(result);

    }
}
