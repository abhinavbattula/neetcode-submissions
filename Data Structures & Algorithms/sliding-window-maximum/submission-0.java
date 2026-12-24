class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        
        List<Integer> res= new ArrayList<>();

        for(int i=0; i<=nums.length -k; i++){
            int max=Integer.MIN_VALUE;
            for(int j=i; j<i+k && j<nums.length; j++){

                max=Math.max(max, nums[j]);
            }
            res.add(max);
        }

        int[] result = new int[res.size()];

        for(int i=0; i<res.size(); i++) {
            result[i]=res.get(i);
        }

        return result;
        
    }
}
