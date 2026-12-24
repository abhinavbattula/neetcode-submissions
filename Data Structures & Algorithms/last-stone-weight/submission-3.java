class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->b-a); //max heap

        for(int i=0; i<stones.length; i++){
            pq.add(stones[i]);
        }

        while(!pq.isEmpty()){
            int y = pq.poll();
            if(pq.isEmpty()) {
                return y;
            }
            int x = pq.poll();
            if(x==y) {
                continue;
            } else if (x<y){
                pq.add(y-x);
            }
            
        }
        return 0;
    }
}
