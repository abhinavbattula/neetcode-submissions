class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet<Integer>();
        for(int i: nums) {
            set.add(i);
        }

        int longest= 0;

        for(int i=0; i<nums.length; i++){

            if(!set.contains(nums[i]-1)) {
                int index=1;
                int length=1;
                while(set.contains(nums[i]+index)){
                   length++;
                   index++;
                }
                longest = Math.max(longest, length);
            }
            
        }
        
        return longest;
    }
}
