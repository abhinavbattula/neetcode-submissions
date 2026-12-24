class Solution {

    public String encode(List<String> strs) {

        StringBuilder s = new StringBuilder();

        for(String word: strs) {
            s.append(word.length()).append("#").append(word);
        }
        return s.toString();
    }

    public List<String> decode(String str) {
        int i=0;
        List<String> result = new ArrayList<>();
        while(i<str.length()){
            int j=i;
            while(str.charAt(j) != '#'){
                j++;
            }

            int length= Integer.parseInt(str.substring(i,j));
            i = j+1+length;
            String word = str.substring(j+1, i);
            result.add(word);

        }

        return result;
    }
}








