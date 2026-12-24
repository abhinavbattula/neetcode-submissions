class Solution {
    public List<List<Integer>> permute(int[] nums) {
        

        return dfs(0, nums);
    }

    private List<List<Integer>> dfs(int i, int[] nums){

        if(i>=nums.length){
            List<List<Integer>> emptyList = new ArrayList();
            emptyList.add(new ArrayList<>());
            return emptyList;
        }
        List<List<Integer>> curList = dfs(i+1, nums);
        List<List<Integer>> tempRes = new ArrayList<>();

        for(int j=0; j<curList.size(); j++){
            for(int k=0; k<curList.get(j).size()+1; k++){
                List<Integer> cur = new ArrayList<>(curList.get(j));
                cur.add(k, nums[i]);
                tempRes.add(cur);
            }
        }

        return tempRes;
    }
}
