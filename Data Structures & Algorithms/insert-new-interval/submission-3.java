class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> res = new ArrayList<>();

        for(int[] interval : intervals){
            if(newInterval==null || interval[1]<newInterval[0]){
                res.add(interval);
            }
            else if(newInterval[1]<interval[0]){
                res.add(newInterval);
                res.add(interval);
                newInterval=null;
            } else {
                newInterval= new int[]{ Math.min(newInterval[0], interval[0]), Math.max(interval[1], newInterval[1])};
            }
        }

        if(newInterval!=null){
            res.add(newInterval);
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
