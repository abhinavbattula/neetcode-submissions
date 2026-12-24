class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String,List<String>> map = new HashMap<>();

        for(int i=0; i<strs.length; i++) {

            int[] intMap = new int[26];

            for(char c : strs[i].toCharArray()) {

                intMap[c - 'a']++;
            }
            String key = Arrays.toString(intMap);

            if(map.containsKey(key)){
                map.get(key).add(strs[i]);
            } else {
                List<String> list = new ArrayList<>();
                list.add(strs[i]);
                map.put(key, list);
            }
            
        }

        List<List<String>> result = new ArrayList<>();

        for(Map.Entry<String,List<String>> m : map.entrySet()){
            result.add(m.getValue());
        }

       return result;
    }
}
