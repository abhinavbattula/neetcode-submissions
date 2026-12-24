class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int l=0;
        int r =matrix.length-1;

        while(l<=r) {
            int mid = l+(r-l)/2;

            if(target<matrix[mid][0]) {
                r=mid-1;
            } else if(target>matrix[mid][matrix[mid].length-1]) {
                l=mid+1;
            } else{
                break;
            }
        }

        int mid = (l+r)/2;
        int start =0;
        int end = matrix[mid].length-1;

        while(start<=end){
            int center = start+(end-start)/2;

            if(matrix[mid][center] == target) {
                return true;
            } else if(matrix[mid][center] > target) {
                end=center-1;
            } else {
                start= center+1;
            }
        }

        return false;
        
    }
}
