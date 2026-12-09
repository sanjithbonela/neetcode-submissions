class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        helper(0, candidates, 0, target, new ArrayList<>(), res);
        return res;
    }

    private void helper(int idx, int[] nums, int curr, int target, List<Integer> subset, List<List<Integer>> res) {
        if(curr == target) {
            res.add(new ArrayList<>(subset));
            return;
        }

        for(int i=idx; i<nums.length; i++) {
            if(i>idx && nums[i] == nums[i-1]) continue;
            if(curr + nums[i] > target) break;

            subset.add(nums[i]);
            helper(i+1, nums, curr + nums[i], target, subset, res);
            subset.remove(subset.size()-1);
        }
    }
}
