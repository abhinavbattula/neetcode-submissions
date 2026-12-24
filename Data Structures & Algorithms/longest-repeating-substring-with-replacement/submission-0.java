class Solution {
    public int characterReplacement(String s, int k) {

        Set<Character> set = new HashSet<>();
        int result=0;

        for(char c: s.toCharArray()){
            set.add(c);
        }

        for(char c: set) {

            int l=0;
            int r=0;
            int count=0;

            while(r<s.length()){

                if(s.charAt(r)==c){
                    count ++;
                }

                while((r-l+1)-count>k){
                    if(s.charAt(l)==c){
                        count--;
                    }
                    l++;
                }

            result=Math.max(r-l+1, result);
            r++;
            }
        }
        return result;
    }
}
