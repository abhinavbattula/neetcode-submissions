class Solution {
    public List<Integer> partitionLabels(String s) {

        Map<Character, Integer> map = new HashMap<>();
        List<Integer> res= new ArrayList<>();
        for(int i=0; i<s.length();i++){
            map.put(s.charAt(i), i);
        }

        int end=map.get(s.charAt(0));
        int size=1;
        int i=0;
        while(i<s.length()) {

            end = Math.max(end, map.get(s.charAt(i)));
            
            if(end==i){
                res.add(size);
                size=0;
                end=map.get(s.charAt(i));
            }

            size++;
            i++;
        }

        return res;
    }
}
