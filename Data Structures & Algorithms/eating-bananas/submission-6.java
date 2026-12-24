class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int l=1;
        Arrays.sort(piles);
        int r=piles[piles.length-1];
        int res=Integer.MAX_VALUE;

        while(l<=r) {
            int k = (l+r)/2;
            long et = 0; // et ==> eating time
            for(int i=0; i<piles.length; i++) {

                et+=Math.ceil((double)piles[i]/(double)k);
            }

            if(et<=h) {
                res= k;
                r=k-1;
            } else {
                l=k+1;
            }
        }

        return res;
        
    }
}
