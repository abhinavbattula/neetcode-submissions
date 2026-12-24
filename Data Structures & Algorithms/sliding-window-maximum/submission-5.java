class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int window=0;
        int l=0;
        int r=0;
        List<Integer> res = new ArrayList<>();
        int currMax=Integer.MIN_VALUE;
        int index=0;
        while(r < nums.length) {
            while(window == k-1 && l<=r) {
                currMax = Math.max(currMax, nums[l]);
                if(l == r) {
                   window--;
                   res.add(currMax);
                   currMax =Integer.MIN_VALUE;
                   index++;
                   l=index;
                   break;
                }
                l++;
            }
                window++;
                r++;
        }
        int [] result = new int[res.size()];
        int e=0;
        for(int i: res) {
            result[e]= i;
            e++;
        }

        return result;
    }
}
