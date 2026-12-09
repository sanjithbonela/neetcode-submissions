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
    int preorderIdx = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<inorder.length; i++) map.put(inorder[i], i);
        
        return helper(preorder, 0, preorder.length-1, map);
    }

    private TreeNode helper(int[] preorder, int left, int right, Map<Integer, Integer> inorderMap) {
        if(left > right) return null;

        int rootVal = preorder[preorderIdx++];
        TreeNode node = new TreeNode(rootVal);

        node.left = helper(preorder, left, inorderMap.get(rootVal) - 1, inorderMap);
        node.right = helper(preorder, inorderMap.get(rootVal) + 1, right, inorderMap);

        return node;
    }
}
