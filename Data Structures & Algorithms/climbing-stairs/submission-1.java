class Solution {
    public int climbStairs(int n) {
        
        return dp(0, n, new int[n]);
    }

    private int dp(int i, int n, int[] memoize){
        if(i>n){
            return 0;
        }
        if(i==n){
            return 1;
        }
         if(memoize[i]>0){
            return memoize[i];
        }

        memoize[i]=dp(i+1,n, memoize) + dp(i+2,n, memoize);
        return memoize[i];
    }
}
