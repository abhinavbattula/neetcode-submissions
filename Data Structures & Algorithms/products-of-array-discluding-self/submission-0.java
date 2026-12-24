class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int[] pre = new int[nums.length];
        int[] post = new int[nums.length];

        for(int i=0; i<nums.length; i++){
            if(i==0){
                pre[i]= nums[i];
            }
            else{
            pre[i]= pre[i-1]*nums[i];
            }
        }
            System.out.println(Arrays.toString(pre));

        for (int i=nums.length-1; i>=0; i--){
            if(i==nums.length-1){
                post[i] = nums[i];
            }
            else {
                post[i]= post[i+1]*nums[i];
            }
        }
            System.out.println(Arrays.toString(post));

        int[] result = new int[nums.length];

        int i=0;
        while(i<nums.length){
            int prec= i-1;
            int postc= i+1;
            if(i==0){
                result[i]= 1*post[postc];
            }
            else if(i==nums.length-1){
                result[i]= pre[prec]*1;
            }
            else{
                result[i]= pre[prec]*post[postc];
            }
            i++;
        }
    return result;

    }
}  
