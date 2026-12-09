class Solution {
    public int[] getConcatenation(int[] nums) {
        var n = nums.length;
        var ans = new int[2 * n];

        for(int i = 0; i<2*n ; i++) {
            if(i<n) {
                ans[i] = nums[i];
            } else {
                ans[i] = nums[i-n];
            }
        }

        return ans;
    }
}