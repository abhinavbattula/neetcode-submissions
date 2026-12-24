class Solution {
    public int minCostClimbingStairs(int[] cost) {
        
        return Math.min(dp(0, cost, cost.length),dp(1, cost, cost.length) );
    }

    private int dp(int index, int[]cost, int n){
        if(index>=n){
            return 0;
        }
        return cost[index]+ Math.min(dp(index+1,cost,n), dp(index+2,cost,n));
    }
}
