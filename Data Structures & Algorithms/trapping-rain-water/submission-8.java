class Solution {
    public int trap(int[] height) {
        
        if(height==null || height.length==0){
            return 0;
        }
        
        int l=0;
        int r=height.length-1;
        int maxLeft= height[l];
        int maxRight=height[r];
        int res=0;

        while(l<r){
            if(maxLeft<maxRight){
                l++;
                res+=Math.max(0,Math.max(0,maxLeft-height[l]));
                maxLeft=Math.max(maxLeft,height[l]);
            } else {
                r--;
                res+=Math.max(0, Math.max(0,maxRight-height[r]));
                maxRight=Math.max(maxRight, height[r]);
            }
        }
        return res;
    }
}
