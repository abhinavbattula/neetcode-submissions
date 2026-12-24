class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        if(strs.length==0 || strs==null){
            return new ArrayList<>();
        }
        Map<String, List<String>> map= new HashMap<>();

        for(int i=0; i<strs.length; i++){

            char[] sortedArr= strs[i].toCharArray();
            Arrays.sort(sortedArr); 
            
            if(map.containsKey(new String(sortedArr))){
                map.get(new String(sortedArr)).add(strs[i]);
            }
            else{
                List<String> anagramList= new ArrayList<>();
                anagramList.add(strs[i]);
                map.put(new String(sortedArr), anagramList);
            }
        }

        List<List<String>> result = new ArrayList<>();
        for(List<String> i: map.values()){
            result.add(i);
        }
        return result;
    }
}
