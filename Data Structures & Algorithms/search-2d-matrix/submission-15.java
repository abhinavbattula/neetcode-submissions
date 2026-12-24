class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l = 0, r = matrix.length - 1;
        int row = -1;

        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (target < matrix[mid][0]) {
                r = mid - 1;
            } else if (target > matrix[mid][matrix[mid].length - 1]) {
                l = mid + 1;
            } else {
                row = mid;
                break;
            }
        }
        if (row == -1)
            return false;

        int left = 0, right = matrix[row].length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (matrix[row][mid] == target)
                return true;
            else if (target > matrix[row][mid])
                left = mid + 1;
            else
                right = mid - 1;
        }
        return false;
    }
}