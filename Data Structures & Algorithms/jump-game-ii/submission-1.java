class Solution {
    public int jump(int[] nums) {

        int result=0;
        int l=0;
        int r=0;

        while(r<nums.length-1){ //when r reaches last index stop the loop
            int farthest=0;
            for(int i=l; i<=r; i++){
                farthest=Math.max(farthest,i+nums[i]);
            }
            l=r+1;
            r=farthest;
            result++;
        }
        
        return result;
    }
}
