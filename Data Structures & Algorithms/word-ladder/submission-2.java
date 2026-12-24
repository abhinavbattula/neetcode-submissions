class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

     Map<String, List<String>> map = new HashMap<>();
     Set<String> visited = new HashSet<>();
     Queue<String> queue = new LinkedList<>();

     for(int i=0; i<wordList.size(); i++){
        String word= wordList.get(i);
        for(int j=0; j<word.length(); j++){
            String pattern = word.substring(0,j)+"*"+word.substring(j+1);
            if(map.get(pattern)==null){
                map.put(pattern, new ArrayList<>());
            }
            map.get(pattern).add(word);
        }
     }

    int res=1;
    queue.add(beginWord);
    while(!queue.isEmpty()){
        int length = queue.size();
        int index= 0;
        while(index<length){
            String word = queue.poll();
            visited.add(word);
            if(word.equals(endWord)){
                return res;
            }
            for(int i=0; i<word.length(); i++){
                 String pattern = word.substring(0,i)+"*"+word.substring(i+1);
                 for(String s : map.getOrDefault(pattern, new ArrayList<String>())){
                    if(!visited.contains(s)){
                        queue.add(s);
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
