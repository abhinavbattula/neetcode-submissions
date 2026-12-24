class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums.length==0){
            return 0;
        }
        
        Set<Integer> set = new HashSet<>();
        
        for(int i=0; i<nums.length; i++){
            set.add(nums[i]);
        }
        int longest=0;

        for(int i=0; i<nums.length;i++) {
            int length=0;
            if(!set.contains(nums[i]-1)) {

                while(set.contains(nums[i]+length)){
                    length++;
                }

               longest=  Math.max(length,longest);
            }
        }

        return longest;
    }
}
