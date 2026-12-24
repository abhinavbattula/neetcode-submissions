class Solution {
    public int maxArea(int[] heights) {
        int res=0;
        int l=0;
        int r=heights.length-1;

        while(l<r){
            int curMax= (r-l)*Math.min(heights[l], heights[r]);
            res= Math.max(res, curMax);

            if(heights[l]<heights[r]){
                l++;
            } else if(heights[l]>heights[r]){
                r--;
            } else{
                l++;
            }
        }

        return res;
    }
}
