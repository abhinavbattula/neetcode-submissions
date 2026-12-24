class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        
        Stack<int[]> stk = new Stack<>();
        int[] res = new int[temperatures.length];

        for(int i=0; i<temperatures.length; i++){
            if(stk.isEmpty()){
                stk.push(new int[]{temperatures[i],i});
                continue;
            }

            while(!stk.isEmpty() &&stk.peek()[0]<temperatures[i]){
                res[stk.peek()[1]] = i-stk.peek()[1];
                stk.pop();
            }
            
            stk.push(new int[]{temperatures[i],i});
        }

        return res;
    }
}
