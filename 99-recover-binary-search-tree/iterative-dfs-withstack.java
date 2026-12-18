// Runtime: 4 ms | Memory: 46 MB
import java.util.Stack;

class Solution {

    public void recoverTree(TreeNode root) {

        Stack<TreeNode> stack = new Stack<>();

        TreeNode first = null;
        TreeNode second = null;
        TreeNode prev = null;
        TreeNode curr = root;

        while (curr != null || !stack.isEmpty()) {

            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }

            curr = stack.pop();

            // Identify incorrect nodes
            if (prev != null && prev.val > curr.val) {

                if (first == null) {
                    first = prev;
                }

                second = curr;
            }

            prev = curr;
            curr = curr.right;
        }

        // Swap incorrect nodes
        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }
}