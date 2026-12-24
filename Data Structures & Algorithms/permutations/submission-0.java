class Solution {
    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> res = new ArrayList<>();

       return helper(0,nums);
    
    }

    private List<List<Integer>> helper(int i, int[] nums) {
        if(i==nums.length){
            List<List<Integer>> baseRes = new ArrayList<>();
            baseRes.add(new ArrayList<>());
            return baseRes;
        }

        List<List<Integer>> interimRes = new ArrayList();
        List<List<Integer>> stackRes = helper(i+1, nums);

        for(List<Integer> perm : stackRes){
            for(int j=0; j<perm.size()+1; j++){
                List<Integer> permCopy = new ArrayList(perm);
                permCopy.add(j,nums[i]);
                interimRes.add(permCopy);
            }
        }
        return interimRes;
    }
}
