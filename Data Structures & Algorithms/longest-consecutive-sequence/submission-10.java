class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int maxLen = 0;

        for(int i: nums){
            set.add(i);
        }

        for (int i=0; i<nums.length; i++) {
            if (!set.contains(nums[i] - 1)) {
                int len = 1;
                while (set.contains(nums[i] + len)) {
                    len++;
                }
                System.out.println(nums[i]);
                maxLen = Math.max(len, maxLen);
            }
        }

        return maxLen;
    }
}
