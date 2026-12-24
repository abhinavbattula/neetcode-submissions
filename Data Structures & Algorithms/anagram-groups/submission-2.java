class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String, List<String>> map = new HashMap<>();

        for(String s : strs){
            int[] c = new int[26];
            for(int i=0; i<s.length(); i++){
                c[s.charAt(i)-'a']++;
            }
            if(map.get(Arrays.toString(c))==null){
                map.put(Arrays.toString(c), new ArrayList<>());
            }
            map.get(Arrays.toString(c)).add(s);
        }

        List<List<String>> res= new ArrayList<>();
        for(List l : map.values()){
            res.add(l);
        }
        return res;
    }
}
