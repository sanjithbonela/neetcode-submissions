class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        var map = new HashMap<Integer, Integer>();

        for(int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        Queue<Map.Entry<Integer, Integer>> queue = new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

        for(Map.Entry<Integer, Integer> e : map.entrySet()) {
            queue.add(e);
        }

        int i = 0;
        var res = new int[k];

        while(i<k) {
            var e = queue.poll();
            res[i] = e.getKey();
            i++;
        }

        return res;
    }
}
