class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);

        List<Integer> curList = new ArrayList<>();

        helper(0, curList, res, candidates, 0, target);
        return res;
    }

    private void helper(int i, List<Integer> curList, List<List<Integer>> res, int[] candidates, int curSum, int target) {

        if(target==curSum){
            res.add(new ArrayList<>(curList));
            return;
        }

        if(curSum> target || i==candidates.length){
            return;
        }

        curSum+=candidates[i];
        curList.add(candidates[i]);
        helper(i+1, curList, res, candidates, curSum, target);
        curSum-=candidates[i];
        curList.remove(curList.size()-1);
        
        while(i+1<candidates.length && candidates[i] == candidates[i+1] ){
            i++;
        }
        helper(i+1, curList, res, candidates, curSum, target);

    }
}
