class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        Map<Character, Integer> map = new HashMap<>();

        char[] firstStr = s.toCharArray();

        for(char c : firstStr){
            
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        char[] secStr= t.toCharArray();
        for(char c : secStr){
            
            if(map.getOrDefault(c,0)<1) {
                return false;
            }
            map.put(c, map.get(c)-1);
        }

        return true;

    }
}
