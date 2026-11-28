class Solution {
    public int maxProfit(int[] prices) {

        int start =0;
        int end =0, max = 0;
        while(end < prices.length){
            if(prices[start] > prices[end]){
                start=end;

            }else{
                max = Math.max(max, (prices[end] - prices[start]));
            }
            end++;
        }
        return max;
        
        
    }
}
