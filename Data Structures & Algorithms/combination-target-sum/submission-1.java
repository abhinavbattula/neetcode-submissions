class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        
        List<List<Integer>> res = new ArrayList<>();

        dfs(0, 0, target, nums, new ArrayList<>(), res);
        return res;
    }

    private void dfs(int index, int curSum, int target, int[] nums, List<Integer> list, List<List<Integer>> res){
        if(index>=nums.length){
            return;
        }
        if(target==curSum){
            res.add(new ArrayList<>(list));
            return;
        }

        if(curSum>target){
            return;
        }

        curSum+=nums[index];
        list.add(nums[index]);
        dfs(index, curSum, target, nums, list, res);
        curSum-=nums[index];
        list.remove(list.size()-1);

        dfs(index+1, curSum, target, nums, list, res);

    }
}
