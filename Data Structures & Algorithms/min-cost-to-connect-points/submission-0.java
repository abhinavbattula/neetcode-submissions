class Solution {
    public int minCostConnectPoints(int[][] points) {

        Map<Integer, List<int[]>> map = new HashMap<>();
        Queue<int[]> minHeap = new PriorityQueue<>((a,b)-> a[0]-b[0]);
        Set<Integer> visited = new HashSet<>();
        Map<Integer, Integer> mst = new HashMap<>();
        for(int i=0; i<points.length; i++){
            for(int j=i+1; j<points.length; j++){
                if(map.get(i)==null){
                    map.put(i, new ArrayList<>());
                }
                if(map.get(j)==null){
                    map.put(j, new ArrayList<>());
                }
                int manhattanDist = (Math.abs(points[i][0]-points[j][0]) + Math.abs(points[i][1]-points[j][1]));
                map.get(i).add(new int[]{j, manhattanDist});
                map.get(j).add(new int[]{i, manhattanDist});

            }
        }

        minHeap.add(new int[] {0,0}); //weight and node
        while(!minHeap.isEmpty()) {
            int[] node = minHeap.poll();
            int w1 = node[0];
            int n1 = node[1];

            if(visited.contains(n1)){
                continue;
            }
            visited.add(n1);
            mst.put(n1, w1);
            for(int[] i : map.getOrDefault(n1,new ArrayList<>())){
                if(visited.contains(i[0])){
                    continue;
                } else {
                    minHeap.add(new int[]{i[1],i[0]});
                }
            }

        }

        int cost=0;
        for(int i: mst.values()){
            cost+=i;
        }

        return cost;
    }
   
}
