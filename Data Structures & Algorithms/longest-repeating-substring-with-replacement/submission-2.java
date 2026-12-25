class Solution {
    public int characterReplacement(String s, int k) {
        int res=0;
        Map<Character, Integer> map = new HashMap<>();

        int l=0;
        for(int r=0; r<s.length(); r++) {
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0)+1);
            if((r-l+1) - Collections.max(map.values())>k){
                map.put(s.charAt(l), map.get(s.charAt(l))-1);
                l++;
            }
            res = Math.max(res, (r-l+1));
        }
        return res;
    }
}
