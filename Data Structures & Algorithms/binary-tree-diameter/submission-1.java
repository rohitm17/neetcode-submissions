class Solution {
    int m = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return m;
    }

    public int height(TreeNode root) {
        if (root == null) return 0;
        if (root.left == null && root.right == null) return 0;

        int vl = 0, vr = 0;
        if (root.left != null)  vl = 1 + height(root.left);
        if (root.right != null) vr = 1 + height(root.right);

        m = Math.max(m, vl + vr);
        return Math.max(vl, vr);
    }
}