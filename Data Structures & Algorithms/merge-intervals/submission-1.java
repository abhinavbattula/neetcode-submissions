class Solution {
    public int[][] merge(int[][] intervals) {
        
        Arrays.sort(intervals, (a,b)->a[0]-b[0]);
        List<int[]> res = new ArrayList<>();
        int[] previous = intervals[0];
        res.add(previous);

        for(int i=1; i<intervals.length; i++) {
            int[] current = intervals[i];
            int curStart = current[0];
            int curEnd = current[1];
            if(previous[1]>=curStart){
                previous= new int[]{Math.min(curStart, previous[0]), Math.max(curEnd, previous[1])};
                res.remove(res.size()-1);
                res.add(previous);
            } else {
                res.add(current);
                previous = current;
            }
        }
        int[][] result = new int[res.size()][2];
        int index=0;
        for(int[] i: res){
            result[index]=i;
            index++;
        }
    return result;
    }
}
