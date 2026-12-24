class Solution {
    public int lengthOfLongestSubstring(String s) {

        if(s.length()<=0) {
            return 0;
        }

        int l=0;
        int r=0;
        Set<Character> set = new HashSet<>();
        int longest=Integer.MIN_VALUE;

        while(r<s.length()) {

            if(set.contains(s.charAt(r))) {
                while(l<=r && set.contains(s.charAt(r))) {
                set.remove(s.charAt(l)); 
                l++;
                }
            } else {
                  longest = Math.max(longest, (r-l)+1);  
            }    

            set.add(s.charAt(r));
            r++;

        }
        return longest;
    }
}
