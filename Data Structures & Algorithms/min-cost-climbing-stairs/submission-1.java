class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int [] memoize= new int[cost.length];
        return Math.min(dp(0, cost, cost.length, memoize), dp(1, cost, cost.length, memoize));
    }

    private int dp(int index, int[]cost, int n, int[] memoize){
        if(index>=n){
            return 0;
        }

        if(memoize[index]>0){
            return memoize[index];
        }
        memoize[index]=cost[index]+ Math.min(dp(index+1,cost,n, memoize), dp(index+2,cost,n, memoize));
        return memoize[index];
    }
}
