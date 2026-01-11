package trees;

class Node {
    int data;
    Node left, right;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class MaxPath {
    int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(Node root) {
        findMax(root);
        return maxSum;
    }

    private int findMax(Node root) {
        if (root == null) return 0;

        int left = Math.max(0, findMax(root.left));
        int right = Math.max(0, findMax(root.right));

        // Update the overall maximum path sum
        maxSum = Math.max(maxSum, left + right + root.data);

        // Return the max path from this node downward
        return root.data + Math.max(left, right);
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);

        MaxPath tree = new MaxPath();
        int maxPathSum = tree.maxPathSum(root);
        System.out.println("Maximum Path Sum of Tree: " + maxPathSum);
    }
}
