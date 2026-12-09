class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        helper(0, nums, target, new ArrayList<>(), res);
        return res;
    }

    private void helper(int idx, int[] nums, int target, List<Integer> subset, List<List<Integer>> res) {
        if(target==0) {
            res.add(new ArrayList<>(subset));
            return;
        }
        if(target<0 || idx>=nums.length) return;

        subset.add(nums[idx]);
        helper(idx, nums, target-nums[idx], subset, res);
        subset.remove(subset.size()-1);
        helper(idx+1, nums, target, subset, res);
    }
}
