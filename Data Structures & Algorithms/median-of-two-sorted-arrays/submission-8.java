class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int[] arr1 = nums1;
        int[] arr2 = nums2;
        int mergedLength = arr1.length + arr2.length;

        // Floor: left partition holds the smaller half.
        // For odd totals the median is therefore the smallest element
        // on the RIGHT side.
        int half = mergedLength / 2;

        int minElementsFromArr1 = 0;
        int maxElementsFromArr1 = arr1.length;

        while (minElementsFromArr1 <= maxElementsFromArr1) {
            int numFromArr1ToLeft = minElementsFromArr1 + (maxElementsFromArr1 - minElementsFromArr1) / 2;
            int numsFromArr2ToLeft = half - numFromArr1ToLeft;

            int maxValFromArr1ToLeft = numFromArr1ToLeft > 0 ? arr1[numFromArr1ToLeft - 1] : Integer.MIN_VALUE;
            int maxValFromArr2ToLeft = numsFromArr2ToLeft > 0 ? arr2[numsFromArr2ToLeft - 1] : Integer.MIN_VALUE;

            int minValFromArr1ToRight = numFromArr1ToLeft < arr1.length ? arr1[numFromArr1ToLeft] : Integer.MAX_VALUE;
            int minValFromArr2ToRight = numsFromArr2ToLeft < arr2.length ? arr2[numsFromArr2ToLeft] : Integer.MAX_VALUE;

            if (maxValFromArr1ToLeft <= minValFromArr2ToRight && maxValFromArr2ToLeft <= minValFromArr1ToRight) {
                if (mergedLength % 2 != 0) {
                    // Left holds the smaller half, so the median is
                    // the smallest element of the right half.
                    return Math.min(minValFromArr1ToRight, minValFromArr2ToRight);
                }
                return (Math.max(maxValFromArr1ToLeft, maxValFromArr2ToLeft) +
                        Math.min(minValFromArr1ToRight, minValFromArr2ToRight)) / 2.0;
            } else if (maxValFromArr1ToLeft > minValFromArr2ToRight) {
                maxElementsFromArr1 = numFromArr1ToLeft - 1;
            } else {
                minElementsFromArr1 = numFromArr1ToLeft + 1;
            }
        }
        return -1;
    }
}