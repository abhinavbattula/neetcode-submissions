class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        
        List<List<Integer>> res = new ArrayList<>();

        Arrays.sort(candidates);

        dfs(0, 0, target, candidates, new ArrayList<>(), res);
        return res;
    }

    private void dfs(int index, int sum, int target, int[] candidates, List<Integer> list, List<List<Integer>> res){
        
        if(sum==target){
            res.add(new ArrayList<>(list));
            return;
        }
        if(index>= candidates.length) {
            return;
        }
        if(sum>target){
            return;
        }

        sum+=candidates[index];
        list.add(candidates[index]);
        dfs(index+1, sum, target, candidates, list,res);
        sum-=candidates[index];
        list.remove(list.size()-1);

        while(index+1<candidates.length && candidates[index]==candidates[index+1]){
            index++;
        }
        dfs(index+1, sum, target, candidates, list, res);

    }
}
