class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] res = new int[k];
        for(int num : nums) {
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        Queue<int[]> queue = 
            new PriorityQueue<>((e1, e2) ->e1[1] - e2[1]);

        for(Map.Entry<Integer, Integer> e : map.entrySet()) {
            queue.add(new int[] {e.getKey(), e.getValue()});
            if(queue.size() > k) queue.poll();
        }

        int ctr = 0;
        while(!queue.isEmpty()) {
            res[ctr] = queue.poll()[0];
            ctr++;
        }

        return res;
    }
}
