class Solution {
    public int maxProfit(int[] prices) {

        Stack<Integer> stock= new Stack<>();

        int min=Integer.MAX_VALUE;
        int maxProfit=Integer.MIN_VALUE;
        
        for(int i: prices){
            min = Math.min(i, min);
            maxProfit = Math.max((i-min), maxProfit);

        }
        
        return maxProfit;
    }
}
