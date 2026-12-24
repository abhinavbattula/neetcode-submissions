class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        
        return dp(0, 0, nums, target);
    }

    private int dp(int i, int sum, int[] nums, int target){
        if(sum==target && i==nums.length){
            return 1;
        }

        if(i>=nums.length){
            return 0;
        }

        int res=0;
        
        res+=dp(i+1, sum+nums[i], nums, target);
        res+=dp(i+1, sum-nums[i], nums, target);
    

        return res;
    }
}
