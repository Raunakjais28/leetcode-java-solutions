// Runtime: 1 ms | Memory: 46.6 MB
import java.util.Stack;

class Solution {

    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {

        if (root1 == null) return root2;
        if (root2 == null) return root1;

        Stack<TreeNode[]> stack = new Stack<>();

        stack.push(new TreeNode[]{root1, root2});

        while (!stack.isEmpty()) {

            TreeNode[] pair = stack.pop();

            TreeNode node1 = pair[0];
            TreeNode node2 = pair[1];

            node1.val += node2.val;

            // Merge left subtree
            if (node1.left == null) {
                node1.left = node2.left;
            } else if (node2.left != null) {
                stack.push(new TreeNode[]{
                    node1.left, node2.left
                });
            }

            // Merge right subtree
            if (node1.right == null) {
                node1.right = node2.right;
            } else if (node2.right != null) {
                stack.push(new TreeNode[]{
                    node1.right, node2.right
                });
            }
        }

        return root1;
    }
}