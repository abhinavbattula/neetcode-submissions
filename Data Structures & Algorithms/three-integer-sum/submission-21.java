class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res= new ArrayList<>();

        for(int i=0; i<nums.length; i++){
             if (nums[i] > 0) break;
            int l=i+1;
            int r = nums.length-1;
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }

            while(l<r){
                int cur= nums[i]+nums[l]+nums[r];
                if(cur==0){
                    List<Integer> curList = new ArrayList<>();
                    curList.add(nums[i]);
                    curList.add(nums[l]);
                    curList.add(nums[r]);
                    res.add(curList);
                    r--;
                    l++;
                    while(l<r && nums[l]==nums[l-1]){
                        l++;
                    }
                } else if(cur>0){
                    r--;
                } else {
                    l++;
                }
            }
        }
        return res;
    }
}
