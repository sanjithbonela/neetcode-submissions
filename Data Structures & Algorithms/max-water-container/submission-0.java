class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int left = 0;
        int right = n-1;

        int max = Integer.MIN_VALUE;

        while(left<right) {
            if(heights[left] < heights[right]) {
                max = Math.max(heights[left] * (right-left), max);
                left++;
            } else {
                max = Math.max(heights[right] * (right-left), max);
                right--;
            }
        }

        return max;
    }
}
