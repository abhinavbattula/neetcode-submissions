class Solution {
    public int[] getConcatenation(int[] nums) {

        int[] res= new int[nums.length*2];
        int s=0;
        
        for(int i=0; i<nums.length*2; i++){
            if(s==nums.length){
                s=0;
            }
            res[i]=nums[s];
            s++;
        }

        return res;
        
    }
}