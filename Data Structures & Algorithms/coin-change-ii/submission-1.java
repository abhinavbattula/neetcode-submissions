class Solution {
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        int[][] memo = new int[coins.length][amount+1];
        for(int i=0; i<coins.length; i++){
            Arrays.fill(memo[i], -1);
        }
        return dp(0, amount,coins, memo);
    }

    private int dp(int i, int amount, int[] coins, int[][] memo){

        if(amount==0){
            return 1;
        }
        if(i>=coins.length){
            return 0;
        }
        if(memo[i][amount]!=-1){
            return memo[i][amount];
        }

        int res= 0;

        if(coins[i]<=amount){
            res+=dp(i, amount-coins[i], coins, memo);
            res+=dp(i+1, amount, coins, memo);
        }
        memo[i][amount]=res;
        return res;

    }
}
