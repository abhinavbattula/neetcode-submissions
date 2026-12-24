class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        int[] prices = new int[n];
        Arrays.fill(prices, Integer.MAX_VALUE);
        prices[src]=0;

        int cost=-1;
        while(cost<k){
            int[] temp= Arrays.copyOf(prices, prices.length);
            for(int i=0; i<flights.length;i++){
                if (prices[flights[i][0]] == Integer.MAX_VALUE) {
                    continue;
                }
                if(prices[flights[i][0]]+flights[i][2]<temp[flights[i][1]]){
                    temp[flights[i][1]]=prices[flights[i][0]]+flights[i][2];
                }
            }
            prices=temp;
            cost++;
        }
    if(prices[dst]==Integer.MAX_VALUE){
        return -1;
    } else {
        return prices[dst];
    }
    }
}
