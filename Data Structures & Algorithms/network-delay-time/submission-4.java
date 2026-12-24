class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> a[0]-b[0]);
        Map<Integer, List<int[]>> map = new HashMap<>();
        Set<Integer> visited = new HashSet<>();
        int res=0;

        for(int i=0; i<times.length; i++){
            if(map.get(times[i][0])==null){
                map.put(times[i][0], new ArrayList<>());
            }
            map.get(times[i][0]).add(new int[]{times[i][2], times[i][1]});
        }

        pq.add(new int[]{0,k});

        while(!pq.isEmpty()){
            int[] node = pq.poll();
             if(visited.contains(node[1])){
                continue;
                }   
            visited.add(node[1]);
            res=node[0];

            for(int[] i : map.getOrDefault(node[1], new ArrayList<>())){
                if(!visited.contains(i[1])){
                    pq.add(new int[]{i[0]+node[0], i[1]});
                }
            }
            }
            if(visited.size()==n){
                return res;
            } 
            return -1;
        }

}
