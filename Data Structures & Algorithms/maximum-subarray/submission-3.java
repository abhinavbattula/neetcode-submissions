class Solution {
    public int maxSubArray(int[] nums) {

        int l=0;
        int r=0;
        int maxResult=Integer.MIN_VALUE;
        int currentMax=0;
        while(r<nums.length){

            if(currentMax<0){
                l=r;
                currentMax=0;
            }

            currentMax=currentMax+nums[r];
            maxResult= Math.max(maxResult, currentMax);
            r++;
        }

        return maxResult;
        
    }
}
