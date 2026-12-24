class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
    int leftLen = nums1.length;
    int rightLen = nums2.length;
    int totalLen = leftLen + rightLen;
    int halfLen = (totalLen + 1) / 2;  // Fix 1: Add 1 for correct partitioning

    // Fix 2: Ensure firstArr is the smaller array for efficiency
    int[] firstArr = leftLen <= rightLen ? nums1 : nums2;
    int[] secondArr = leftLen <= rightLen ? nums2 : nums1;

    int l = 0;
    int r = firstArr.length;  // Fix 3: Should be length, not length-1

    while (l <= r) {
        int i = l + (r - l) / 2;
        int j = halfLen - i;
        
        // Fix 4: Correct array access - should be [i-1], not [i-0]
        int firstLeft = i > 0 ? firstArr[i - 1] : Integer.MIN_VALUE;
        int firstRight = i < firstArr.length ? firstArr[i] : Integer.MAX_VALUE;
        int secondLeft = j > 0 ? secondArr[j - 1] : Integer.MIN_VALUE;
        int secondRight = j < secondArr.length ? secondArr[j] : Integer.MAX_VALUE;

        if (firstLeft <= secondRight && secondLeft <= firstRight) {
            if (totalLen % 2 == 1) {  // Fix 5: Odd length logic
                return Math.max(firstLeft, secondLeft);
            } else {  // Fix 6: Even length logic
                return (Math.max(firstLeft, secondLeft) + Math.min(firstRight, secondRight)) / 2.0;
            }
        } else if (firstLeft > secondRight) {
            r = i - 1;  // Fix 7: Correct binary search update
        } else {
            l = i + 1;  // Fix 8: Correct binary search update
        }
    }
    return -1;
}
}
