class Solution {
    public int[][] kClosest(int[][] points, int k) {
        var pq = new PriorityQueue<int[]>((a, b) -> -(a[0] * a[0] + a[1] * a[1]) + (b[0] * b[0] + b[1] * b[1]));
        for(int[] point : points) {
            pq.add(point);
            if(pq.size() > k) pq.poll();
        }

        int[][] result = new int[k][2];
        int i = 0;
        while(!pq.isEmpty()) {
            result[i] = pq.poll();
            i++;
        }

        return result;
    }
}
