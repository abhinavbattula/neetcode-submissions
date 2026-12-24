class Solution {
    public int trap(int[] height) {

        int l=0;
        int r=height.length-1;
        int leftmax=height[l];
        int rightmax=height[r];
        int res=0;

        while(l<r){
            if(leftmax<rightmax){
                
                res+=leftmax-height[l];
                l++;
                leftmax=Math.max(leftmax, height[l]);
            }
            else {
               
                res+=rightmax-height[r];
                 r--;
                rightmax=Math.max(rightmax,height[r]);
            }
        }
        
        return res;
    }
}
