class Solution {
    public int findTargetSumWays(int[] nums, int target) {


        return dp(0, 0, nums, target, new HashMap<String, Integer>());
    }

    private int dp(int i, int sum, int[] nums, int target, Map<String,Integer> memo){
        if(sum==target && i==nums.length){
            return 1;
        }

        if(i>=nums.length){
            return 0;
        }

        if(memo.containsKey(i+"_"+sum)){
            return memo.get(i+"_"+sum);
        }

        int res=0;
        
        res+=dp(i+1, sum+nums[i], nums, target, memo);
        res+=dp(i+1, sum-nums[i], nums, target, memo);

        memo.put(i+"_"+sum,res);

        return res;
    }
}
