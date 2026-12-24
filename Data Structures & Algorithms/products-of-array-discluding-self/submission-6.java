class Solution {
    public int[] productExceptSelf(int[] nums) {

        int[] forward = new int[nums.length];
        int[] backward = new int[nums.length];
        int[] result = new int[nums.length];

        for(int i=0; i<nums.length; i++){

            if(i==0){
                forward[i]= nums[i];
                continue;
            }
            forward[i]= forward[i-1]*nums[i];
        }

        for(int i=nums.length-1; i>=0; i--) {
            if(i==nums.length-1){
                backward[i]= nums[i];
                continue;
            }
            backward[i]=backward[i+1]*nums[i];
        }


        for(int i=0; i<nums.length; i++) {
            if(i==0){
                result[0]= backward[1];
                continue;
            }
            if(i==nums.length-1){
                result[i]=forward[i-1];
                continue;
            }
            result[i]= forward[i-1]*backward[i+1];
        }
        
        return result;
    }
}  
