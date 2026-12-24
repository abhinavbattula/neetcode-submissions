class Solution {
    public int coinChange(int[] coins, int amount) {
        
        int result= dp(coins,amount, new HashMap<>());
        return result==Integer.MAX_VALUE ? -1 : result;
    }

    private int dp(int[] coins, int amount, Map<Integer,Integer> map){

        if(amount==0){
            return 0;
        }

        if(map.get(amount)!=null){
            return map.get(amount);
        }

        int result= Integer.MAX_VALUE;

        for(int coin: coins){
            if(amount-coin>=0){
                int res= dp(coins, amount-coin, map);
                if(res!=Integer.MAX_VALUE){
                result=Math.min(result, res+1);
                }
            }
        }
        map.put(amount,result);
        return result;
    }
}
