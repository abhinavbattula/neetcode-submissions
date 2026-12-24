class Solution {
    public int reverseBits(int n) {
        
        int res=0; // result is 32 0 bits initially 
        for(int i=0; i<32; i++){
            int bit = (n>>i) & 1; // moved bits in n to right by i value etc: fist 0 time then 1 then 2...
            res = res | (bit<<31-i); //result alredy contains previous bits then do OR operation
        }

        return res;
    }
}
