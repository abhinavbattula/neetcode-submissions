class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        
        Set<Integer> good = new HashSet<>();

        for(int[] i: triplets) {
            if(i[0]>target[0] || i[1]>target[1] || i[2]>target[2]){
                continue;
            }

            for(int j=0; j<i.length; j++){
                if(i[j]==target[j]){
                    good.add(j);
                }
            }
        }
        return good.size()==target.length;
    }
}
