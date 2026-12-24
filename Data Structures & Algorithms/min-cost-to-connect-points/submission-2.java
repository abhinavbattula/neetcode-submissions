class Solution {
    public int minCostConnectPoints(int[][] points) {

        Map<Integer, List<int[]>> map = new HashMap<>();
        Set<Integer> visited = new HashSet<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[0]-b[0]);
        int res=0;

        for(int i=0; i<points.length; i++){
            for(int j=i+1; j<points.length; j++){
                if(map.get(i)==null){
                    map.put(i, new ArrayList<>());
                }
                if(map.get(j)==null){
                    map.put(j,new ArrayList<>());
                }
                int distance = Math.abs(points[i][0]-points[j][0])+Math.abs(points[i][1]-points[j][1]);
                map.get(i).add(new int[]{distance, j});
                map.get(j).add(new int[]{distance, i});
            }
        }
        pq.add(new int[]{0,0}); //taking for point as zero since we used 0 of the starting point in the above loop
        while(visited.size()<points.length){
            int[] node = pq.poll();
            if(visited.contains(node[1])){
                continue;
            }
            visited.add(node[1]);
            res+=node[0];

            for(int[] i : map.getOrDefault(node[1], new ArrayList<>())){
                if(!visited.contains(i[1])){
                    pq.add(new int[]{i[0],i[1]});
                }
            }

        }
        return res;
    }
}
