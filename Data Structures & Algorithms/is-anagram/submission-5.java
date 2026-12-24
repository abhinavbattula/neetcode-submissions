class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length()!=t.length()){
            return false;
        }

        Map<Character, Integer> map = new HashMap<>();

        for(Character c :s.toCharArray()){

            if(map.get(c)!=null){
                map.put(c, map.get(c)+1);
            }
            else{
                map.put(c, 1);
            }
        }

        for(Character c: t.toCharArray()){
            if(map.get(c)==null||map.get(c)==0){
                return false;
            } 
            else {
                map.put(c, map.get(c)-1);
            }
        }

        return true;
    }
}
