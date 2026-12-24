class Solution {
    public int largestRectangleArea(int[] heights) {
        
        int res=0;
        Stack<int[]> stk = new Stack<>();
        for(int i=0; i<heights.length; i++) {
            int curHeight = heights[i];
            int prevIndex=i;
            while(!stk.isEmpty() && stk.peek()[0]>curHeight) {
                int[] node = stk.pop();
                prevIndex=node[1];
                res=Math.max(res, (i-node[1]) * node[0]);
            }
            stk.push(new int[]{curHeight, prevIndex});
        }

        int lastIndex=heights.length;
        System.out.println("LastIndex::"+ lastIndex);
        while(!stk.isEmpty()) {
            int[] node = stk.pop();
            System.out.println(Arrays.toString(node));
            res=Math.max(res, (lastIndex-node[1]) * node[0]);
        }

        return res;
    }
}
