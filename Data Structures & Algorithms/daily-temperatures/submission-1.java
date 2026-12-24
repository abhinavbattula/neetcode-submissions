class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        Stack<Integer[]> stack = new Stack();
        int[] result = new int[temperatures.length];

        for(int i=0; i<temperatures.length; i++) {

            Integer[] pair = new Integer[2];
            pair[0] = temperatures[i];
            pair[1] = i;

            while(!stack.isEmpty() && stack.peek()[0] < temperatures[i]){
                result[stack.peek()[1]] = i - stack.peek()[1];
                stack.pop();
                }
                stack.push(pair);
            }
    
        
        return result;
    }
}
