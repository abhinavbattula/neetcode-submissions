class Solution {
    public int characterReplacement(String s, int k) {

        Map<Character, Integer> map = new HashMap<>();

        int l=0;
        int r=0;
        int result=Integer.MIN_VALUE;

        while(r<s.length()) {

            map.put(s.charAt(r), map.getOrDefault(s.charAt(r),0)+1);

            while( (r-l+1) - Collections.max(map.values())>k) {
               map.put(s.charAt(l), map.get(s.charAt(l))-1);
               l++;
            }
            System.out.println((r-l+1) - Collections.max(map.values()));
            result= Math.max(result, (r-l+1)); 
            r++;
        }

        return result;
        
    }
}
