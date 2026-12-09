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
    public boolean isValidBST(TreeNode root) {
        Integer hi = Integer.MAX_VALUE;
        Integer lo = Integer.MIN_VALUE;

        return helper(root, hi, lo);
    }

    private boolean helper(TreeNode node, Integer hi, Integer lo) {
        if(node == null) return true;
        if(node.val >= hi || node.val <= lo) return false;

        return helper(node.left, node.val, lo) && helper(node.right, hi, node.val);
    }
}
