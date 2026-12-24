class Solution {
    public int largestRectangleArea(int[] heights) {
        int maxArea= 0; 
        Stack<int[]> st = new Stack<>();

        for(int i=0; i< heights.length; i++) {

            int poppedIndex=i;
            maxArea= Math.max(maxArea,heights[i]);
            while(!st.isEmpty() && st.peek()[1]>heights[i]) {

                maxArea= Math.max(maxArea, st.peek()[1]* (i-st.peek()[0]));
                poppedIndex=st.pop()[0];
            }
            
            st.push(new int[]{poppedIndex, heights[i]});        
        }
        if(!st.isEmpty()){
            
            while(!st.isEmpty()){
                maxArea= Math.max(maxArea, st.peek()[1]* (heights.length-st.peek()[0]));
                st.pop();
            }
        }

    return maxArea;
    }
}
