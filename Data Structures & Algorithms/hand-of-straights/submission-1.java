class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {

        if(hand.length%groupSize>0){
            return false;
        }

        Map<Integer, Integer> countMap = new HashMap<>();

        for(int i=0; i<hand.length; i++){
            countMap.put(hand[i], countMap.getOrDefault(hand[i],0)+1);
        }
        Queue<Integer> queue = new PriorityQueue<>(countMap.keySet());

        while(!queue.isEmpty()){
            int card=queue.peek();

            for(int i=card; i<card+groupSize; i++){
                if(!countMap.containsKey(i)){
                    return false;
                }
                countMap.put(i, countMap.get(i)-1);
                if(countMap.get(i)==0){
                //    if(queue.peek()!=i){
                //         return false;
                //     }
                    queue.poll();
                    countMap.remove(i);
                }
                
            }
        }
        return true;

    }
}
