class Solution {
    public boolean checkInclusion(String s1, String s2) {

        Map<Character, Integer> fmap = new HashMap<>();

        for(int i=0; i<s1.length();i++) {
            fmap.put(s1.charAt(i), fmap.getOrDefault(s1.charAt(i),0)+1);
        }
        
        for(int i=0; i<s2.length(); i++) {
            int count =0;
            Map<Character, Integer> smap = new HashMap<>();

            for(int j=i; j<s2.length(); j++) {

                smap.put(s2.charAt(j), smap.getOrDefault(s2.charAt(j),0)+1);

                if(smap.getOrDefault(s2.charAt(j),0) > fmap.getOrDefault(s2.charAt(j),0)) {
                    break;
                }

                if(smap.getOrDefault(s2.charAt(j),0) ==fmap.getOrDefault(s2.charAt(j),0)) {
                    count++;
                }

                if(count==fmap.size()) {
                    return true;
                }
            }
        }

        return false;
        
    }
}
