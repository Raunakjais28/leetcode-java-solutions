// Runtime: 1 ms | Memory: 46.2 MB

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int val) { this.val = val; }
 * }
 */

class Solution {

    int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        findMax(root);
        return maxSum;
    }

    private int findMax(TreeNode root) {

        if (root == null) {
            return 0;
        }

        // Ignore negative path sums
        int left = Math.max(0, findMax(root.left));
        int right = Math.max(0, findMax(root.right));

        // Maximum path passing through current node
        int currentSum = root.val + left + right;

        // Update global maximum
        maxSum = Math.max(maxSum, currentSum);

        // Return maximum one-sided path
        return root.val + Math.max(left, right);
    }
}
