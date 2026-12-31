/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    boolean ans=true;
    public boolean isBalanced(TreeNode root) {
        height(root);
       return this.ans;
    }
     public int height(TreeNode root) {
        if (root == null) return 0;
        if (root.left == null && root.right == null) return 0;

        int vl = 0, vr = 0;
        if (root.left != null)  vl = 1 + height(root.left);
        if (root.right != null) vr = 1 + height(root.right);

        if(Math.abs(vl-vr)>1){
           this.ans = false;
        }
        return Math.max(vl, vr);
    }
}
