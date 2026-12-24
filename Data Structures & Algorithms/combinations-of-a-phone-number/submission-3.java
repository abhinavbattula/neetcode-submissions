class Solution {
    public List<String> letterCombinations(String digits) {

        if(digits.length()<1){
            return new ArrayList<>();
        }

        Map<Character, String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        List<String> res = new ArrayList<>();

        dfs(0, new StringBuilder(""), digits, res, map);
        return res;
    }

    private void dfs(int index, StringBuilder s, String digits, List<String> res, Map<Character, String> map){

        if(s.length()==digits.length()){
            res.add(new String(s.toString()));
            return;
        }

        for(int i = 0; i<map.get(digits.charAt(index)).length(); i++){
            s.append(map.get(digits.charAt(index)).charAt(i));
            dfs(index+1, s, digits, res, map);
            s.deleteCharAt(s.length()-1);
        }
    }
}
