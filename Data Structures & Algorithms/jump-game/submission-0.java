class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        int[] maxIdx = new int[n];

        for(int i=0; i<n; i++) {
            maxIdx[i] = Math.min(nums[i] + i, n-1);
        }

        boolean[] arr = new boolean[n];

        arr[n-1] = true;

        for(int i=n-2; i>=0; i--){
            var temp = false;
            helper(arr, i, maxIdx[i]);
        }

        return arr[0];
    }

    private boolean helper(boolean[] arr, int idx, int maxIdx) {

        for(int i=idx; i<=maxIdx; i++) {
            if(arr[i]) {
                arr[idx] = true;
                return true;
            }
        }
        arr[idx] = false;
        return false;
    }
}
