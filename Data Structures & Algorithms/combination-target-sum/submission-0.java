class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        
        List<List<Integer>> res = new ArrayList<>();

        helper(0, new ArrayList<Integer>(), res, 0, target, nums );
        return res;
    }

    private void helper(int i, List<Integer> curList, List<List<Integer>> res, int curSum, int target, int[] nums) {

        if(i == nums.length || curSum>target) {
            return; 
        } 
        if( curSum == target) {
            res.add(new ArrayList<>(curList));
            return;
        }

        curSum+=nums[i];
        curList.add(nums[i]);
        helper(i, curList, res, curSum, target, nums);
        curSum-=nums[i];
        curList.remove(curList.size()-1);
        helper(i+1, curList, res, curSum, target, nums);
    }
}
