class Solution {
    public int trap(int[] height) {
        if (height == null || height.length == 0) {
            return 0;
        }
        int l=0;
        int r= height.length-1;
        int result=0;
        int leftMax = height[l];
        int rightMax = height[r];
        
        while(l<r){

            if(leftMax<rightMax){
                l++;
                leftMax= Math.max(leftMax, height[l]);
                result += Math.max((Math.min(leftMax, rightMax) - height[l]),0);
                
            }

            else {
                r--;
                rightMax = Math.max(rightMax, height[r]);
                result += Math.max((Math.min(leftMax, rightMax) - height[r]),0);
                 

            }
        }

        return result;
    }
}
