class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> res = new ArrayList<>();

        for(int[] i: intervals){
            if(newInterval==null || i[1]<newInterval[0]){
                res.add(i);
            } else if(newInterval[1]<i[0]){
                res.add(newInterval);
                res.add(i);
                newInterval=null;
            } else {
                newInterval= new int[]{Math.min(i[0],newInterval[0]), Math.max(i[1], newInterval[1])};
            }
        }

         if(newInterval!=null){
            res.add(newInterval);
        }

        int[][] result = new int[res.size()][2];
        int index=0;
        for(int[] i: res){
            result[index] =i;
            index++; 
        }

        return result;
    }
}
