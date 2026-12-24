class Solution {
    public int leastInterval(char[] tasks, int n) {
        
        Queue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        Queue<int[]> q = new LinkedList<>();

        int[] counts = new int[26];
        for(int i : tasks){
            counts[i-'A']++;
        }

        for(int i: counts) {
            if(i>0){
            pq.offer(i);
            }
        }

        int times=0;
        while(!pq.isEmpty() || !q.isEmpty()) {
            times++;

            if(pq.isEmpty()){
                times=q.peek()[1];
            } else {
                int task = pq.poll()-1;
                if(task>0){
                    q.add(new int[]{task, times+n});
                }
            }

            if(!q.isEmpty() && q.peek()[1]==times){
                pq.offer(q.poll()[0]);
            }
        }
    return times;

    }
}
