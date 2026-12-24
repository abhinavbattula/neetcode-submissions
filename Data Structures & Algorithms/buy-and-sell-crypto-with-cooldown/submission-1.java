class Solution {
    public int maxProfit(int[] prices) {

        return dp(0, true, prices, new HashMap<String, Integer>());
        
    }

    private int dp(int i, boolean buying, int[] prices, Map<String, Integer> map){
        String cachedKey= i+"_"+buying;
        if(i>=prices.length){
            return 0;
        }
        if(map.get(cachedKey) != null){
            return map.get(cachedKey);
        }

        int cooldown = dp(i+1, buying, prices, map);

       if(buying){
            int buy= dp(i+1, false, prices, map)-prices[i];
            map.put(cachedKey, Math.max(buy,cooldown));
       } else {
            int sell= dp(i+2,true, prices, map)+prices[i];
            map.put(cachedKey,  Math.max(sell,cooldown));
       }

       return map.get(cachedKey);
    }
}
