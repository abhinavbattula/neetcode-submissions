class Solution {
    public int singleNumber(int[] nums) {
        int result=0;
        for(int i: nums){
            result=i^result; //XOR of any number(n) with 0 is n
        }
        return result;
    }
}
