// Runtime: 3 ms | Memory: 43.4 MB

import java.util.*;

class Solution {

    public List<List<Integer>> verticalTraversal(TreeNode root) {

        List<int[]> nodes = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();

        // Step 1: Collect node positions using DFS
        dfs(root, 0, 0, nodes);

        // Step 2: Sort by column, row, and value
        nodes.sort((a, b) -> {

            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }

            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }

            return Integer.compare(a[2], b[2]);
        });

        // Step 3: Group sorted nodes by column
        Integer previousCol = null;

        for (int[] node : nodes) {

            int col = node[0];
            int value = node[2];

            if (previousCol == null || col != previousCol) {
                result.add(new ArrayList<>());
                previousCol = col;
            }

            result.get(result.size() - 1).add(value);
        }

        return result;
    }

    private void dfs(TreeNode root, int row, int col,
                     List<int[]> nodes) {

        if (root == null) {
            return;
        }

        nodes.add(new int[]{col, row, root.val});

        dfs(root.left, row + 1, col - 1, nodes);
        dfs(root.right, row + 1, col + 1, nodes);
    }
}
