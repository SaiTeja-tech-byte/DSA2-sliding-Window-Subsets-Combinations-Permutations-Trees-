package trees;
import java.util.*;

class Node{
    int data;
    Node left,right;
    public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
}
public class zigZag {
public static List<List<Integer>> Zig(Node root){
List<List<Integer>> result=new ArrayList<>();
 Queue<Node> q=new LinkedList<>();
 q.offer(root);
 boolean flag=true;
 while(!q.isEmpty()){
    int size =q.size();
    LinkedList<Integer> level=new LinkedList<>();
    for (int i = 0; i < size; i++) {
        Node node=q.poll();
        if(flag){
            level.addLast(node.data);
        }
        else{
            level.addFirst(node.data);
        }
        if(node.left!=null) q.offer(node.left);
        if(node.right!=null) q.offer(node.right);
    }
    result.add(level);
    flag=!flag;
 }
 return result;
}

    public static void main(String[] args) {
        Node root=new Node(1);
         root.left=new Node(2);
         root.right=new Node(3);
         root.left.left=new Node(4);
         root.left.right=new Node(5);
         root.right.right=new Node(6);
         List<List<Integer>> Ans=Zig(root);
        for (List<Integer> level : Ans) {
            System.out.println(level);
        }
    }
}
