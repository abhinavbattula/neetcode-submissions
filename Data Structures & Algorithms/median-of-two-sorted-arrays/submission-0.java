class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
    
    int[] A = nums1;
    int[] B = nums2;
    
    if(nums1.length > nums2.length){
        A = nums2; 
        B = nums1;
    }

    int l = 0;
    int r = A.length; // Include empty partition
    int length = nums1.length + nums2.length;
    int halflen = length / 2;

    while(l <= r){
        int mid = l + (r - l) / 2;
        int j = halflen - mid;

        int Aleft = mid == 0 ? Integer.MIN_VALUE : A[mid - 1];
        int Aright = mid == A.length ? Integer.MAX_VALUE : A[mid];
        int Bleft = j == 0 ? Integer.MIN_VALUE : B[j - 1]; 
        int Bright = j == B.length ? Integer.MAX_VALUE : B[j];

        if(Aleft <= Bright && Bleft <= Aright) {
            if(length % 2 != 0){
                return Math.min(Aright, Bright);
            }
            else {
                return (Math.max(Aleft, Bleft) + 
                       Math.min(Aright, Bright)) / 2.0;
            }
        }
        else if(Aleft > Bright){
            r = mid - 1;
        }
        else{
            l = mid + 1;
        }
    }

    return -1;
}

    }

