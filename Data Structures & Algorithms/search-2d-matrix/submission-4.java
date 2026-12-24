public class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l=0;
        int r = matrix.length-1;
        while(l<=r){
            int mid= (l+r)/2;
            if(target > matrix[mid][matrix[0].length-1]){
                l=mid+1;
            }
            else if(target < matrix[mid][0]){
                r=mid-1;
            }
            else {
                break;
            }
        }

        // if(!(l<=r)){
        //     return false;
        // }

        int low=0;
        int high=matrix[0].length-1;
        int newMid=(r+l)/2; 
        while(low<=high){
            int center= (low+high)/2;
            if(matrix[newMid][center]>target){
                high= center-1;
            }
            else if(matrix[newMid][center]<target){
                low=center+1;
            }
            else{
                return true;
            }
        }
        return false;
    }
}