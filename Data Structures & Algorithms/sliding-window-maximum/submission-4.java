class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        List<Integer> res= new ArrayList<>();
        
        Deque<Integer> deq= new LinkedList<>();
        int l=0;
        int r=0;

        while(r<nums.length){

            while(!deq.isEmpty() && nums[deq.getLast()]<nums[r]){
               deq.removeLast(); 
            }
            deq.add(r);

            while(l>deq.getFirst()){
                deq.removeFirst();
            }

            if((r+1)>=k){
                res.add(nums[deq.getFirst()]);
                l++;
            }

            r++;
        }
        
        int[] result = new int[res.size()];
        for(int i=0; i<res.size(); i++) {
            result[i]=res.get(i);
        }

        return result;
        
    }
}
