class Solution {
    public int lastStoneWeight(int[] stones) {
        if(stones.length <1){
            return 0;
        }
        Queue<Integer> pq = new PriorityQueue<Integer>(Collections.reverseOrder());

        for(int i: stones){
            pq.add(i);
        }

        while(pq.size()>1) {

           int first = pq.poll();
           int second = pq.poll();
           if(first-second==0){
            continue;
           } else {
            pq.add(first-second);
           }
        }
        
        return pq.peek()!= null? pq.peek() : 0;
    }
}
