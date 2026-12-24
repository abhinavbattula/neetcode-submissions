class Solution {
    public boolean canPartition(int[] nums) {
        //check recursion solution to understand
        if(Arrays.stream(nums).sum() %2 != 0) {
            return false;
        }

        int target=Arrays.stream(nums).sum()/2;
        Set<Integer> set = new HashSet<>();
        set.add(0);

        for(int i=nums.length-1; i>=0; i--){
            Set<Integer> tempSet= new HashSet<>();
            for(int j : set){
                if (j + nums[i] == target) {
                    return true;
                }
                tempSet.add(nums[i]+j);
                tempSet.add(j);
            }
            set=tempSet;
        }

        return set.contains(target);    
    }
}
