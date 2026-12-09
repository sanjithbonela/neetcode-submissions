class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        var rows = matrix.length;
        var cols = matrix[0].length;

        var l=0;
        var r = rows*cols-1;

        while(l<=r) {
            var m = l + (r-l)/2;
            var row = m/cols;
            var col = m%cols;

            if(target > matrix[row][col]) {
                l = m+1;
            } else if(target < matrix[row][col]) {
                r = m-1;
            } else return true;
        }

        return false;
    }
}
