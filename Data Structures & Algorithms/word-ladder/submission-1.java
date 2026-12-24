class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if(wordList.size()<1){
            return 0;
        }
        if (!wordList.contains(endWord)) {
            return 0;
        }

        Map<String, List<String>> map = new HashMap<>(); //adj list
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        wordList.add(beginWord);

        for(String word: wordList){
            for(int i=0;i<word.length();i++){
                String pattern = word.substring(0, i) +"*"+word.substring(i+1);
                if(map.get(pattern)==null){
                    map.put(pattern, new ArrayList<>());
                }   
                map.get(pattern).add(word);
            }
        }
        queue.add(beginWord);
        visited.add(beginWord);
        int res=1;
        while(!queue.isEmpty()) {
            int length= queue.size();
            int index=0;
            while(index<length){
                String str = queue.poll();
                if(str.equals(endWord)){
                    return res;
                }
                for(int i=0; i< str.length(); i++){
                    String pattern = str.substring(0,i)+"*"+str.substring(i+1);
                    for(String neighbor : map.get(pattern)) {
                        if(!visited.contains(neighbor)){
                            queue.add(neighbor);
                            visited.add(neighbor);
                        }
                    }
                }
                index++;
            }
            res++;
        }
        return 0;
    }
}
