class Solution {
    private int longest;

    public int longestUnivaluePath(TreeNode root) {
        longest = 0;
        dfs(root);
        return longest;
    }

    // Returns the longest matching path extending downward from this node.
    private int dfs(TreeNode node) {
        if (node == null) return 0;

        int left = dfs(node.left);
        int right = dfs(node.right);

        int leftPath = 0;
        int rightPath = 0;

        if (node.left != null && node.left.val == node.val) {
            leftPath = left + 1;
        }
        if (node.right != null && node.right.val == node.val) {
            rightPath = right + 1;
        }

        longest = Math.max(longest, leftPath + rightPath);
        return Math.max(leftPath, rightPath);
    }
}