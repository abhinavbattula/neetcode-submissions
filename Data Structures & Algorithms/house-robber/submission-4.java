class Solution {
    public int rob(int[] nums) {
        int[] memo = new int[nums.length];
        return dp(0,nums, memo);
        
    }

    private int dp(int n, int[] nums, int[] memo){
        if(n>=nums.length){
            return 0;
        }
        if(memo[n]>0){
            return memo[n];
        }

        memo[n]=Math.max(dp(n+1, nums, memo), nums[n] + dp(n+2, nums, memo));
        return memo[n];
    }
}
