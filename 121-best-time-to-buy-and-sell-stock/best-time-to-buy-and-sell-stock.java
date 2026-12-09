class Solution {
    public int maxProfit(int[] prices) {
        int max = 0;
        int min = Integer.MAX_VALUE;
        for(int right = 0;right < prices.length ; right++){
            if(prices[right] < min){
               min = prices[right];
            }
            if(prices[right] - min > max){
                max = prices[right] - min;
            }
        }
        return max;
    }
}