// Runtime: 6 ms | Memory: 46.1 MB
import java.util.*;

class Solution {

    public void recoverTree(TreeNode root) {
        List<TreeNode> nodes = new ArrayList<>();

        inorder(root, nodes);

        List<Integer> values = new ArrayList<>();

        for (TreeNode node : nodes) {
            values.add(node.val);
        }

        Collections.sort(values);

        for (int i = 0; i < nodes.size(); i++) {
            nodes.get(i).val = values.get(i);
        }
    }

    private void inorder(TreeNode root, List<TreeNode> nodes) {
        if (root == null) {
            return;
        }

        inorder(root.left, nodes);
        nodes.add(root);
        inorder(root.right, nodes);
    }
}