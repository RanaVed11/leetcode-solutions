import java.util.*;

class Solution {
    public TreeNode createBinaryTree(int[][] descriptions) {
        Map<Integer, TreeNode> nodes = new HashMap<>();
        Set<Integer> children = new HashSet<>();

        for (int[] d : descriptions) {
            int parentValue = d[0];
            int childValue = d[1];
            boolean isLeft = d[2] == 1;

            TreeNode parent = nodes.computeIfAbsent(parentValue, TreeNode::new);
            TreeNode child = nodes.computeIfAbsent(childValue, TreeNode::new);

            if (isLeft) {
                parent.left = child;
            } else {
                parent.right = child;
            }

            children.add(childValue);
        }

        for (int value : nodes.keySet()) {
            if (!children.contains(value)) {
                return nodes.get(value);
            }
        }

        return null;
    }
}