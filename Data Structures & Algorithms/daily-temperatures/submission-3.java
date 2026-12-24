class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] res = new int[temperatures.length];

        Stack<int[]> stk = new Stack<>();
        stk.push(new int[]{temperatures[0], 0});
        for(int i=1; i<temperatures.length; i++) {

            while(!stk.isEmpty() && stk.peek()[0]<temperatures[i]){
                int[] node = stk.pop();
                res[node[1]]= i-node[1];
            }
           stk.push(new int[]{temperatures[i], i});
            
        }
        
        return res;
    }
}
