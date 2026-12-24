class Solution {
    public int[][] kClosest(int[][] points, int k) {
        
        PriorityQueue<double[]> pq = new PriorityQueue<>((a,b)->Double.compare(b[0], a[0]));

        for(int i=0; i<points.length; i++){
            double dist = (points[i][0]) * (points[i][0]) + (points[i][1])*(points[i][1]);
            pq.add(new double[]{dist, points[i][0], points[i][1]});
            if(pq.size()>k){
                pq.poll();
            }
        }

        int[][] res = new int[k][2];
        int i =0;
        while(k>0){
            double[] node = pq.poll();
            res[i][0]= (int)node[1];
            res[i][1]= (int)node[2];
            k--;
            i++;
        }
        return res;
    }
}
