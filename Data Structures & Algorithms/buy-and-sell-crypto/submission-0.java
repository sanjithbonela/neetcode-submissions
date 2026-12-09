class Solution {
    public int maxProfit(int[] prices) {
        var minCost = prices[0];
        var maxProfit = 0;

        for(int price : prices) {
            minCost = Math.min(minCost, price);
            maxProfit = Math.max(maxProfit, price - minCost);
        }

        return maxProfit;
    }
}
