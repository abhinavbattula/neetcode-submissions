class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

    Map<Integer, List<int[]>> map = new HashMap<>(); //adj map
    Set<Integer> visited = new HashSet<>();
    Queue<int[]> minHeap = new PriorityQueue<>((a,b)-> a[0]-b[0]);
    int result =0;

    for(int[] i: times){
        if(map.get(i[0])== null){
            map.put(i[0], new ArrayList<int[]>());
        }
        int[] node = new int[]{i[1],i[2]};
        map.get(i[0]).add(node);
    }

    minHeap.add(new int[]{0, k});

    while(!minHeap.isEmpty()) {
        int[] node = minHeap.poll();
        int n1 =node[1];
        int w1 = node[0];

        if(visited.contains(n1)){
            continue;
        }
        result=w1;
        visited.add(n1);
        for(int[] i : map.getOrDefault(n1, new ArrayList<int[]>())) {
            if(!visited.contains(i[0])){
                minHeap.add(new int[]{i[1]+w1, i[0]});
            }
        }
    }

    if(visited.size()==n){
        return result;
    } else {
        return -1;
    }
        
    }
}
