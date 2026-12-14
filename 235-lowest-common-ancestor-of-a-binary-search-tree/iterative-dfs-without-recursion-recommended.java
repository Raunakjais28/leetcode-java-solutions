// Runtime: 6 ms | Memory: 47.1 MB

class Solution {

    public TreeNode lowestCommonAncestor(
            TreeNode root, TreeNode p, TreeNode q) {

        while (root != null) {

            // Move to the left subtree
            if (p.val < root.val && q.val < root.val) {
                root = root.left;
            }

            // Move to the right subtree
            else if (p.val > root.val && q.val > root.val) {
                root = root.right;
            }

            // Split point or one node equals root
            else {
                return root;
            }
        }

        return null;
    }
}
