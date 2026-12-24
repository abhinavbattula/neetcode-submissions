class Solution {
    public int rob(int[] nums) {

        if(nums.length<2){
            return nums[0];
        }
        
        return Math.max(houseRobberI(nums, 0,nums.length-1), houseRobberI(nums, 1, nums.length));
    }

    private int houseRobberI(int[] nums, int start, int end) {
        int rob1=0;
        int rob2=0;

        //(rob1, rob2, n, n+1, n+2,....)
        //check recursion solution to understand

        for(int i=start; i<end; i++){
            int temp=Math.max(rob1+nums[i], rob2);
            rob1=rob2;
            rob2=temp;
        }
        return rob2;
    }
}
