class Solution {
    public int minCostClimbingStairs(int[] cost) {
    //     int [] memoize= new int[cost.length];
    //     return Math.min(dp(0, cost, cost.length, memoize), dp(1, cost, cost.length, memoize));
    // }

    // private int dp(int index, int[]cost, int n, int[] memoize){
    //     if(index>=n){
    //         return 0;
    //     }

    //     if(memoize[index]>0){
    //         return memoize[index];
    //     }
    //     memoize[index]=cost[index]+ Math.min(dp(index+1,cost,n, memoize), dp(index+2,cost,n, memoize));
    //     return memoize[index];

            //  -------Bottom-up---------  //

        int baseCase=0; //cost to reach top from top is 0
        int[] tempCost= new int[cost.length+1];
        for(int i=0; i<cost.length; i++){
            tempCost[i]=cost[i];
        }
        tempCost[tempCost.length-1]=baseCase;

        for(int i=tempCost.length-2; i>=0; i--){ //starting at the last but one value
            int oneStep = tempCost[i+1];
            int twoStep = (i+2 < tempCost.length ? tempCost[i+2] : 0);
            tempCost[i]= tempCost[i]+Math.min(oneStep, twoStep);
        }

        return Math.min(tempCost[0], tempCost[1]);

    }
}
