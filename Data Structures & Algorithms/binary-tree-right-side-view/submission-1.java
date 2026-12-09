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
    Map<Integer, List<Integer>> map = new HashMap<>();

    public List<Integer> rightSideView(TreeNode root) {
        helper(root, 0);
        
        List<Integer> res = new ArrayList<>();
        int l = 0;
        while(map.containsKey(l)) {
            var list = map.get(l);
            res.add(list.get(list.size()-1));
            l++;
        }

        return res;
    }

    private void helper(TreeNode node, int level) {
        if(node == null) return;

        var list = map.getOrDefault(level, new ArrayList<Integer>());
        list.add(node.val);
        map.put(level, list);
        helper(node.left, level+1);
        helper(node.right, level+1);
    }
}
