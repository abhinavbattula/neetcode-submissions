class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        if(nums.length<1){
            return new ArrayList();
        }

        int target =0;
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<List<Integer>>();

        for(int i=0; i<nums.length; i++) {
            int l=i+1;
            int r=nums.length-1;
            if (nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            while(l<r) {

                int sum= nums[i]+nums[l]+nums[r];
             if(sum == target) {
                result.add(Arrays.asList(nums[i],nums[l],nums[r]));
                l++;
                r--;
                    while (l < r && nums[l] == nums[l - 1]) {
                        l++;
                    }
             } else if(sum>target) {
                r--;
             } else {
                l++;
             }

            }

        }
        return result;
        
    }
}
