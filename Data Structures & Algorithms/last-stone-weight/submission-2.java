class Solution {
    public int lastStoneWeight(int[] stones) {
        if(stones.length == 0) return 0;
        if(stones.length == 1) return stones[0];
        Queue<Integer> pq = new PriorityQueue<>((a, b) -> b-a);
        for(int s : stones) {
            pq.add(s);
        }
        
        int res = 0;
        while(pq.size()>1) {
            int h1 = pq.poll();
            int h2 = pq.poll();
            int temp = Math.abs(h1 - h2);

            if(temp!=0) pq.add(temp);
        }

        return pq.size() == 0 ? 0 : pq.poll();
    }
}
