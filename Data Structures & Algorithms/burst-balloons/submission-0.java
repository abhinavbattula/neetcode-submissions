class Solution {
    public int maxCoins(int[] nums) {
        //what if we burst the balloon last
        int[] newNums = new int[nums.length+2];
        newNums[0]=newNums[newNums.length-1]=1;
        for(int i=0; i<nums.length; i++){
            newNums[i+1]=nums[i];
        }

        return dp(1, newNums.length-2, newNums);
    }

    private int dp(int l, int r, int[] nums){
        if(l>r){
            return 0;
        }

        int max=0;
        for(int i=l; i<=r;i++){
            int coins= nums[l-1] * nums[i] * nums[r+1] + 
                        dp(l, i-1, nums) +
                        dp(i+1, r, nums);
            max=Math.max(max,coins);            
        }

        return max;
    }
}
