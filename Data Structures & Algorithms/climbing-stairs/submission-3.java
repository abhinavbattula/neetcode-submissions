class Solution {
    public int climbStairs(int n) {
        
    //     return dp(0, n, new int[n]);
    // }

    // private int dp(int i, int n, int[] memoize){
    //     if(i>n){
    //         return 0;
    //     }
    //     if(i==n){
    //         return 1;
    //     }
    //      if(memoize[i]>0){
    //         return memoize[i];
    //     }

    //     memoize[i]=dp(i+1,n, memoize) + dp(i+2,n, memoize);
    //     return memoize[i];

                //----Bottom-Up approach-----//

    int last=1;
    int lastMinusOne=1;
    int result=1;

    for(int i=n-2; i>=0; i--){
        result=last+lastMinusOne;
        int temp = lastMinusOne;
        lastMinusOne=result;
        last=temp;
    }
    return result;

    }
}
