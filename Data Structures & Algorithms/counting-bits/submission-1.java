class Solution {
    public int[] countBits(int n) {
        int[] result= new int[n+1];    
        for(int i=0; i<=n; i++){
            int count=0;
            int c=i; // assign it to new variable other wise we will be
                            // moving bits from i and it will cause infinite loop
            while(c>0){
                if((c&1) ==1){
                    count++;
                }
                c=c>>1;
            }
            result[i]=count;
        }
        return result;
        
    }
}
