class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Ensure arr1 is less than arr1
       // it is more efficient to run binary search over smallest array  
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int[] arr1 = nums1;
        int[] arr2 = nums2;
        int mergedLength = arr1.length + arr2.length;
        
        // Adding 1 ensures the left partition contains 
        // one extra element for odd totals. 
        // Thus, for odd total lengths, the median is always
        // the maximum element on the left.
        int half = (mergedLength + 1) / 2; 

        // IMPORTANT: we operate by numbers of elements to select, not by indices.
        // int half is our target size - how many elements to select for 
        // the left-hand side array (or bucket if you will).

        // Instead of pointers we use number of elements 
        // we select from each array to have HALF elements
        int minElementsFromArr1 = 0;
        int maxElementsFromArr1 = arr1.length;

        while (minElementsFromArr1 <= maxElementsFromArr1) {
            // Examining theories regarding how many elements to include on the left-hand side

            // We select from arr1 using binary search approach - by dividing the search scope by 2
            int numFromArr1ToLeft = minElementsFromArr1 + (maxElementsFromArr1 - minElementsFromArr1) / 2;
            
            // Select remaining elements from arr2
            int numsFromArr2ToLeft = half - numFromArr1ToLeft;

            // These are real values not indices.
            // Logic: did we select any elements from arr1 or arr2?
            //   then - use max value that we selected (at index num - 1)
            //   else - use Integer.MIN_VALUE
            int maxValFromArr1ToLeft = numFromArr1ToLeft > 0 ? arr1[numFromArr1ToLeft - 1] : Integer.MIN_VALUE;
            int maxValFromArr2ToLeft = numsFromArr2ToLeft > 0 ? arr2[numsFromArr2ToLeft - 1] : Integer.MIN_VALUE;
            
            // What is the first element that goes to right-side array (bucket)? 
            // Logic: are there any elements left after we selected for left?
            //   then - use min Value left (at index num)
            //   else - use Integer.MAX_VALUE
            int minValFromArr1ToRight = numFromArr1ToLeft < arr1.length ? arr1[numFromArr1ToLeft] : Integer.MAX_VALUE;
            int minValFromArr2ToRight = numsFromArr2ToLeft < arr2.length ? arr2[numsFromArr2ToLeft] : Integer.MAX_VALUE;

            // Check if partition is valid
            if (maxValFromArr1ToLeft <= minValFromArr2ToRight && maxValFromArr2ToLeft <= minValFromArr1ToRight) {
                if (mergedLength % 2 != 0) {
                    return Math.max(maxValFromArr1ToLeft, maxValFromArr2ToLeft);
                }
                return (Math.max(maxValFromArr1ToLeft, maxValFromArr2ToLeft) + 
                        Math.min(minValFromArr1ToRight, minValFromArr2ToRight)) / 2.0;
            } else if (maxValFromArr1ToLeft > minValFromArr2ToRight) {
                // Too many elements from arr1, move left
                maxElementsFromArr1 = numFromArr1ToLeft - 1;
            } else { //maxValFromArr2ToLeft > minValFromArr1ToRight
                // Too few elements from arr1, move right
                minElementsFromArr1 = numFromArr1ToLeft + 1;
            }
        }
        return -1;
    }
}