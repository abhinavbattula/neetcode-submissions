class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums.length==0){
            return 0;
        }
        
        Set<Integer> set = new HashSet<>();
        int res=1;
        for(int i=0; i<nums.length; i++){
            set.add(nums[i]);
        }

        for(int i=0; i<nums.length; i++){
            if(set.contains(nums[i])){
                int temp=nums[i]-1;
                int count=1;
                while(set.contains(temp)){
                    count++;   
                    res=Math.max(res,count);
                    temp=temp-1;
                    
                }
            }
        }

        return res;
    }
}
