class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        
        List<List<Integer>> res = new ArrayList<>();

        dfs(0, nums, new ArrayList<>(), res);
        return res;
    }

    private void dfs(int index, int[] nums, List<Integer> list, List<List<Integer>> res){
        if(index==nums.length){
            res.add(new ArrayList<>(list));
            return;
        }

        list.add(nums[index]);
        dfs(index+1, nums, list, res);
        list.remove(list.size()-1);

        dfs(index+1, nums, list, res);

    }
}
