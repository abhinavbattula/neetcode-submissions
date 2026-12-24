class Solution {
    public boolean isPalindrome(String s) {

        int l=0;
        int r=s.length()-1;

        while(l<r){
            
            while(!isAlphaNumeric(s.charAt(l)) && l<r){
                l++;
            }
            while (!isAlphaNumeric(s.charAt(r)) && l<r){
                r--;
            }
            if(s.toLowerCase().charAt(l) != s.toLowerCase().charAt(r)){
                return false;
            }
            l++;
            r--;
        }

        return true;
        
    }

    private boolean isAlphaNumeric(char c) {
        return ('a'<= c && c<='z') ||
                ('A'<= c && c<='Z') ||
                ('0'<= c && c <='9');
    }
}
