class Solution {
    public int[] productExceptSelf(int[] nums) {

        int[] straight = new int[nums.length];
        int[] reverse = new int[nums.length];

        straight[0]=nums[0];
        reverse[nums.length-1]= nums[nums.length-1];

        for(int i=1; i<nums.length; i++){
            
            straight[i] = straight[i-1]* nums[i];

        }

        for(int i=nums.length-2; i>=0; i--){

            reverse[i]= reverse[i+1] * nums[i];
        }

        int[] result = new int[nums.length];

        for(int i=0; i<nums.length; i++) {
            int prec = i-1;
            int post = i+1;
            if(i==0) {
                result[i] = reverse[post]; 
            } else if(i==nums.length-1){
                result[i] = straight[prec];
            } else {
            result[i]= straight[prec] * reverse[post];
            }
        }

        return result;
        
    }
}  
