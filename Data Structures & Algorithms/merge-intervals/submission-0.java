class Solution {
    public int[][] merge(int[][] intervals) {

        List<int[]> res = new ArrayList<>();
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        res.add(intervals[0]);

        for(int i=1; i<intervals.length; i++){
            int[] node= intervals[i];
            int nodeStart= node[0];
            int nodeEnd = node[1];
            int[] prev = res.get(res.size()-1);
            int prevStart= prev[0];
            int prevEnd = prev[1];

            if(nodeStart<= prevEnd){
                res.remove(res.size()-1);
                res.add(new int[]{Math.min(nodeStart, prevStart), Math.max(nodeEnd, prevEnd)});
            } else{
                res.add(intervals[i]);
            }
        }

        int index=0;
        int[][] result= new int[res.size()][2];
        for(int[] i: res){
            result[index]=i;
            index++;
        }   
        return result;
    }
}
