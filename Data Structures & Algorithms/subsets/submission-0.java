class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        helper(0, nums, new ArrayList<Integer>(), res);
        return res;
    }

    private void helper(int idx, int[] nums, List<Integer> subset, List<List<Integer>> res) {
        if(idx<0 || idx>=nums.length) {
            res.add(new ArrayList<>(subset));
            return;
        }
        subset.add(nums[idx]);
        helper(idx+1, nums, subset, res);
        subset.remove(subset.size()-1);
        helper(idx+1, nums, subset, res);
    }
}
