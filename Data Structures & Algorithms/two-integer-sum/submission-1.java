class Solution {
    public int[] twoSum(int[] nums, int target) {
        var i = -1;
        var j = -1;
        var map = new HashMap<Integer, Integer>();

        for(int p=0; p<nums.length; p++) {
            if(!map.containsKey(target-nums[p])) {
                map.put(nums[p], p);
            } else{
                i = p;
                j = map.get(target-nums[p]);
            }
        }

        return new int[]{Math.min(i, j), Math.max(i, j)};
    }
}
