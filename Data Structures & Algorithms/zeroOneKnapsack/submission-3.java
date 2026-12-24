class Solution {
    public int maximumProfit(List<Integer> profit, List<Integer> weight, int capacity) {
        
        int[][] dp = new int[weight.size()][capacity+1];

        for(int i=0; i<=capacity; i++){
            if(i>=weight.get(0)){
                dp[0][i]=profit.get(0);
            }  
        }

        for(int i=1; i<weight.size(); i++){
            for(int j=0; j<dp[0].length; j++){
                int skip=dp[i-1][j];
                int curProfit=0;
                if(j>=weight.get(i)){
                    curProfit= profit.get(i)+dp[i-1][j-weight.get(i)];
                }
                dp[i][j]= Math.max(curProfit, skip);
            }
        }

        return dp[weight.size()-1][capacity];
    }
}
