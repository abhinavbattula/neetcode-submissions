class Solution {
    public int rob(int[] nums) {
    //     int[] memo = new int[nums.length];
    //     return dp(0,nums, memo);
        
    // }

    // private int dp(int n, int[] nums, int[] memo){
    //     if(n>=nums.length){
    //         return 0;
    //     }
    //     if(memo[n]>0){
    //         return memo[n];
    //     }

    //     memo[n]=Math.max(nums[n] + dp(n+2, nums, memo), dp(n+1, nums, memo));
    //     return memo[n];
    // 
        if(nums.length<2){
            return nums[0];
        }
        int last=nums[nums.length-1];
        int lastButOne= nums[nums.length-2];
        int temp=0;
        for(int i=nums.length-3; i>=0; i--){

            temp=Math.max(nums[i]+last, lastButOne);
            last=lastButOne;
            lastButOne=temp;
        }
    return Math.max(lastButOne,last);
    }
}
