class Solution {
    public int maxProfit(int[] prices) {

        // int min=Integer.MAX_VALUE;
        // int maxProfit=Integer.MIN_VALUE;
        
        // for(int i: prices){
        //     min = Math.min(i, min);
        //     maxProfit = Math.max((i-min), maxProfit);

        // }
        // return maxProfit;
        int maxProfit=0;
        int l=0;
        int r=1;
        while(r<prices.length) {
            
            if(prices[l]> prices[r]){
                l++;
            }
            else{
            maxProfit = Math.max(prices[r]-prices[l], maxProfit); 
            r++;  
            }
            
        }
        return maxProfit;
    }
}
