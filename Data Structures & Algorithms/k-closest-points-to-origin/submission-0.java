class Solution {
    public int[][] kClosest(int[][] points, int k) {

        PriorityQueue<int[]> pq = new PriorityQueue<int[]>((a,b)->b[0]-a[0]);

        for(int[] i: points){
            pq.add(new int[]{i[0]*i[0] + i[1]*i[1], i[0], i[1]});
            if(pq.size()>k){
                pq.poll();
            }
        }

        int[][] res = new int[k][2];
        int index=0;
        while(!pq.isEmpty()) {

            int[] i= pq.poll();
            res[index][0]= i[1];
            res[index][1]= i[2];
            index++;
        }
        
        return res;

    }
}
