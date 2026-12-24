class Solution {
    public int maxArea(int[] heights) {
        
        int max= Integer.MIN_VALUE;
        int l=0;
        int r=heights.length-1;
        while(l<r) {
            max= Math.max(max, (r-l)*Math.min(heights[l],heights[r]));
            if(heights[l]<heights[r]){
                l++;
            } else{
                r--;
            }
        }
        
        return max;
    }
}
