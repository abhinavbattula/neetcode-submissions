class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        Arrays.sort(piles);

        int l=1;
        int r=piles[piles.length-1];
        int min=Integer.MAX_VALUE;

        while(l<=r) {

            int mid = (l+r)/2;
            long hours=0;

            for(int i=0; i<piles.length; i++) {
                hours+=Math.ceil((double)(piles[i])/mid) ;
            }
        
            if(hours>h) {
                l=mid+1;
            }
            else {
                min= Math.min(min,mid);
                r= mid-1;
            }
            
        }

        return min;

    }
}
