class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> res = new ArrayList<>();

        for(int[] interval : intervals){
            if(newInterval == null || newInterval[0]>interval[1]){
                res.add(interval);
            }
            else if(newInterval[1]<interval[0]){
                res.add(newInterval);
                res.add(interval);
                newInterval=null;
            } else{
                newInterval = new int[]{Math.min(newInterval[0],interval[0]), Math.max(newInterval[1],interval[1])};
            }
        }

        if(newInterval!=null){
            res.add(newInterval);
        }

        int[][] result = new int[res.size()][2];
        int index=0;
        for(int[] i: res){
            result[index]=new int[]{i[0],i[1]};
            index++;
        }
        
        return result;
    }
}
