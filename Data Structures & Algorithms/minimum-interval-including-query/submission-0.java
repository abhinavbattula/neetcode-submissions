class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {

        Map<Integer, Integer> map = new HashMap<>();

        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b)-> a[0]-b[0]);

        Arrays.sort(intervals, (a,b)-> a[0]-b[0]);

        int[] res = new int[queries.length];

        int i=0;

        for(int j : Arrays.stream(queries).sorted().toArray()){

            while(i<intervals.length && j>=intervals[i][0]){
                heap.add(new int[]{intervals[i][1]-intervals[i][0]+1, intervals[i][1]});
                i++;
            }

            while(!heap.isEmpty() && heap.peek()[1]<j) {
                heap.poll();
            }

            if(!heap.isEmpty()) {
                map.put(j, heap.peek()[0]);
            } else {
                map.put(j, -1);
            }
        }
        
        int index=0;
        for(int k : queries){
            res[index]= map.get(k);
            index++;
        }

        return res;
    }
}
