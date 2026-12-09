class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int gasSum = 0;
        int costSum = 0;
        for(int g : gas) gasSum+=g;
        for(int g : cost) costSum+=g;

        if(gasSum < costSum) return -1;

        int pos = 0;
        int total = 0;

        for(int i=0; i<cost.length; i++) {
            total += gas[i] - cost[i];
            if(total < 0) {
                total = 0;
                pos = i+1;
            }
        }

        return pos;
    }
}
