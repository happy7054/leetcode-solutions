class Solution {
    public int maxProfit(int[] prices) {
        int low = 999999, best = 0;
        for(int i=0; i<(prices.length); i++){
            best = Math.max(best, prices[i]-low);
            low = Math.min(low, prices[i]);
        }
        return best;
    }
}