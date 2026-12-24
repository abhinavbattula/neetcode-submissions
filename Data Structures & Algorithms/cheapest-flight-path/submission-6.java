class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        //Bellman Ford Algorithm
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
                if(prices[flights[i][0]]+flights[i][2]<temp[flights[i][1]]){//always compare against temp array 
                //because with in the same loop other node might change it to less value or we already have found
                //the min value and next node in the loop should not override with the bigger value 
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
