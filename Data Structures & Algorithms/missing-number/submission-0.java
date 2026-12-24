class Solution {
    public int missingNumber(int[] nums) {

        int sum1 = Arrays.stream(nums).sum();
        int sum2=0;
        for(int i=0; i<=nums.length; i++){
            sum2+=i;
        }
        return sum2-sum1;
    }
}
