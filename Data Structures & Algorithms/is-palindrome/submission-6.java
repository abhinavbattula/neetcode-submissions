class Solution {
    public boolean isPalindrome(String s) {
        
        char[] array = s.toLowerCase().toCharArray();
        int l=0;
        int r= s.length()-1;

        while(l<r){

            while(!isAlphaNum(array[l]) && l<r) {
                l++;
            }

            while(!isAlphaNum(array[r]) && l<r ) {
                r--;
            }

            if(array[l]!=array[r]){
                return false;
            }
            l++;
            r--;
        }

        return true;
    }

    private boolean isAlphaNum(char c) {

        return  'a' <= c && c <= 'z' ||
                'A' <= c && c <= 'Z' ||
                '0' <= c && c <= '9';
    }
}
