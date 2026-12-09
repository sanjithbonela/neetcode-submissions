class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];
        return Math.max(helper(Arrays.copyOfRange(nums, 0, n-1)), helper(Arrays.copyOfRange(nums, 1, n)));
    }

    private int helper(int[] nums) {
        int a = 0;
        int b = 0;

        for(int i=0; i<nums.length; i++) {
            int temp = Math.max(a + nums[i], b);
            a = b;
            b = temp;
        }

        return b;
    }
}
