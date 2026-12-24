class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq= new LinkedList<Integer>();

        int[] res = new int[nums.length-k+1];
        int l=0;
        int r=0; 

        while(r<nums.length) {

            while(!dq.isEmpty() && nums[dq.getLast()]<nums[r]){
                dq.removeLast();
            }
             dq.add(r);

             if(l>dq.getFirst()){
                dq.removeFirst();
             }

             if(r+1>=k) {
                res[l]= nums[dq.getFirst()];
                l++;
             }
            r++;
        }
        return res;
    }
}
