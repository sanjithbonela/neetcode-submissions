class Solution {
    public int search(int[] nums, int target) {
        int lo = 0;
        int high = nums.length-1;

        while(lo<=high) {
            var mid = (high + lo)/2;
            if(target == nums[mid]) return mid;
            else if(target > nums[mid]) lo = mid+1;
            else high = mid-1;
        }

        return -1;
    }
}
