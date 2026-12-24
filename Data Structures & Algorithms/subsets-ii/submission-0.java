class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        
        List<List<Integer>> res = new ArrayList<>();

        Arrays.sort(nums);

        helper(0, new ArrayList<>(), res, nums);
        
        return res;
    }

    private void helper(int i, List<Integer> curList, List<List<Integer>> resList, int[] nums){
        if(i== nums.length) {
             resList.add(new ArrayList<>(curList));
             return;
        }

        curList.add(nums[i]);
        helper(i+1, curList, resList, nums);
        curList.remove(curList.size()-1);

        while(i+1 < nums.length && nums[i]==nums[i+1]){
            i=i+1;
        }

        helper(i+1, curList, resList, nums);
    }
}
