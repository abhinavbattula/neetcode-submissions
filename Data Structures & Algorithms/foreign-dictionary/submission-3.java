class Solution {
    public String foreignDictionary(String[] words) {

        Map<Character, Set<Character>> map = new HashMap<>();
        Set<Character> visited = new HashSet<>();
        Set<Character> cycle = new HashSet<>();
        StringBuilder res = new StringBuilder("");

         for (String word : words) {
            for (char c : word.toCharArray()) {
                map.putIfAbsent(c, new HashSet<>());
            }
        }

        for(int i=0; i< words.length-1; i++){
            String w1=words[i];
            String w2=words[i+1];
            int minLen = Math.min(w1.length(), w2.length());

            if(w1.length()>w2.length() &&
                w1.substring(0, minLen).equals(w2.substring(0, minLen))){
                return ""; //look at second example to understand this conditions
            }
            for(int j=0; j<minLen; j++){
                if(w1.charAt(j)!=w2.charAt(j)){
                    map.get(w1.charAt(j)).add(w2.charAt(j));
                    break;
                }
            }
        }
        for(char c: map.keySet()) {
            if(dfs(c, res, cycle, visited, map)==false){
                return "";
            }
        }

        return res.reverse().toString();
      
    }

    private boolean dfs(char c, StringBuilder res, Set<Character>visited, Set<Character>cycle,Map<Character, Set<Character>> map ){

        if(cycle.contains(c)){
            return false;
        }
        if(visited.contains(c)){
            return true;
        }

        cycle.add(c);
        for(char i: map.getOrDefault(c, new HashSet<>())){
            if(dfs(i, res, visited,cycle, map)==false){
                return false;
            }
        }
        visited.add(c);
        cycle.remove(c);
        res.append(c);
        return true;
    }
}
