class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        
        Stack<int[]> st = new Stack<>();
        int[] result = new int[temperatures.length];
        
        
        for (int i=0; i<temperatures.length; i++) {

            while(!st.isEmpty() && st.peek()[0]< temperatures[i]) {

                result[st.peek()[1]] = i - st.peek()[1];
                st.pop();
            }
            st.push(new int[]{temperatures[i], i});
        }

        return result;
    }
}
