class Solution {
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> resList = new ArrayList();

        helper(0, new ArrayList<Integer>(), resList, nums );
        return resList;
    }

    private void helper(int i, List<Integer> curList, List<List<Integer>> resList, int[]nums){

        if(i==nums.length){
            resList.add(new ArrayList(curList));
            return;
        }

        curList.add(nums[i]);
        helper(i+1, curList, resList, nums);
        curList.remove(curList.size()-1);

        helper(i+1, curList, resList, nums);
    }
}
