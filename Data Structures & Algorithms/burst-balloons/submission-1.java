class Solution {
    public int maxCoins(int[] nums) {
        //what if we burst the balloon last
        int[] newNums = new int[nums.length+2];
        newNums[0]=newNums[newNums.length-1]=1;
        for(int i=0; i<nums.length; i++){
            newNums[i+1]=nums[i];
        }

        int[][]memo = new int[newNums.length][newNums.length];
        for(int i=0; i<newNums.length; i++){
            Arrays.fill(memo[i], -1);
        }

        return dp(1, newNums.length-2, newNums,memo);
    }

    private int dp(int l, int r, int[] nums, int[][] memo){
        if(l>r){
            return 0;
        }

        if(memo[l][r] !=-1){
            return memo[l][r];
        }

        int max=0;
        for(int i=l; i<=r;i++){
            int coins= nums[l-1] * nums[i] * nums[r+1] + 
                        dp(l, i-1, nums, memo) +
                        dp(i+1, r, nums, memo);
            max=Math.max(max,coins);            
        }
        memo[l][r]=max;

        return max;
    }
}
