class Solution {
    public int maxProfit(int[] prices) {
        int min =Integer.MAX_VALUE;
        int profit = 0;
        int maxprofit=0;
        for(int i=0;i<prices.length;i++){
            if(min>prices[i]){
                min=prices[i];
            }else{
                profit = prices[i]-min;
                maxprofit = Math.max(maxprofit, profit);
            }
        }
        return maxprofit;
    }
}