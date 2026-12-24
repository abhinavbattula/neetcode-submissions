class Solution {
    public String minWindow(String s, String t) {

        Map<Character, Integer> haveMap = new HashMap<>();
        Map<Character, Integer> needMap = new HashMap<>();

        for(char i : t.toCharArray()) {
            haveMap.put(i, haveMap.getOrDefault(i,0)+1);
        }
        int need = haveMap.size();
        int have = 0;
        int[] res = new int[] {-1,-1};
        int reslen = Integer.MAX_VALUE;
       
        int l=0; 
        int r =0;
        while(r < s.length()) {

            char c = s.charAt(r);
            needMap.put(c, needMap.getOrDefault(c, 0) +1);
            
            if(haveMap.containsKey(s.charAt(r)) && haveMap.get(c) == needMap.get(c)) {
                have++;
            }

            while(need == have) {
                if(reslen > r-l) {
                    reslen= r-l;
                    res[0]=l;
                    res[1]=r;
                }
                char leftc = s.charAt(l);
                needMap.put(leftc, needMap.get(leftc)-1);
                if(haveMap.containsKey(leftc) && needMap.get(leftc) < haveMap.get(leftc)) {
                    have--;
                }
                l++;
            }
            r++;
        }

        return reslen == Integer.MAX_VALUE ? "" : s.substring(res[0],res[1]+1);
    }
}
