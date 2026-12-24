class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();

        int index = 0;
        for(int i: nums){
            map.put(i, index);
            index++;
        }

        for(int i=0; i<nums.length; i++){

            if(map.containsKey(target-nums[i]) && i != map.get(target-nums[i])){
                return new int[]{i, map.get(target-nums[i])};
            }

        }
        return new int[0];
    }
}
