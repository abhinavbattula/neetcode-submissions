class Solution {
    public int largestRectangleArea(int[] heights) {

        int maxArea = 0;
        Stack<int[]> stack = new Stack<>();

        for(int i=0; i<heights.length; i++){
            int index=i;
            while(!stack.isEmpty() && heights[i]<stack.peek()[0]){
                maxArea= Math.max(maxArea, (i-stack.peek()[1])*stack.peek()[0]);
                index=stack.peek()[1];
                stack.pop();
            }
            stack.push(new int[]{heights[i], index});
        }

        for(int[] i: stack){
            maxArea=Math.max(maxArea,(heights.length-i[1])* i[0]);
        }
        return maxArea;
    }
}
