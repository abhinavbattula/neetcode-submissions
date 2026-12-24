class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b)->a[0]-b[0]);

        int res=0;
        int preEnd = intervals[0][1];

        for(int i=1; i<intervals.length; i++){
            int[] current = intervals[i];
            int curStart = current[0];
            int curEnd = current[1];
            if(preEnd>curStart){
                res++;
                preEnd=Math.min(preEnd, curEnd);
            } else{
                preEnd= curEnd;
            }
        }

        return res;
    }
}
