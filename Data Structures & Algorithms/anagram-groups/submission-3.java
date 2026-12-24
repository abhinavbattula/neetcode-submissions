class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> result = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();

        for(int i=0; i<strs.length; i++){
            int[] count = new int[26];
            for(int j=0; j<strs[i].length(); j++){
                count[strs[i].charAt(j) - 'a']++;
            }
            String anagram = Arrays.toString(count);
            if(map.containsKey(anagram)){
                map.get(anagram).add(strs[i]);
            }
            else {
                List<String> list = new ArrayList<>();
                list.add(strs[i]);
                map.put(anagram, list);
            }
        }

        for(Map.Entry<String, List<String>> entry : map.entrySet()) {
            result.add(entry.getValue());
        }

        return result;
        
    }
}
