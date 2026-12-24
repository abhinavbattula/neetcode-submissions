class KthLargest {

    int k;
    int[] nums;
    Queue<Integer> pq;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.nums= nums;
        this.pq = new PriorityQueue<>(k);
        for(int i: nums){
            this.pq.add(i);
            if(pq.size()>k){
                pq.poll();
            }
        }

    }
    
    public int add(int val) {
        
        pq.add(val);
        if(pq.size()>this.k) {
            pq.poll();
        }
        return pq.peek();
    }
}
