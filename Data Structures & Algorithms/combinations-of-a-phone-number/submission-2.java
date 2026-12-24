class Solution {
    public List<String> letterCombinations(String digits) {
        if(digits.length()<1){
            return Collections.emptyList();
        }

        List<String> res = new ArrayList();
        Map<Character, String> map = new HashMap<>();
        StringBuilder sb = new StringBuilder();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        dfs(0, map, digits, sb, res);
        return res;
    }

    private void dfs(int i, Map<Character, String> map, String digits, StringBuilder sb, List<String> res) {

            if(sb.length()== digits.length()){
                res.add(new String(sb.toString()));
                return;
            }

            for(int j=0; j<map.get(digits.charAt(i)).length(); j++){

                sb.append(map.get(digits.charAt(i)).charAt(j));
                dfs(i+1, map, digits, sb, res);
                sb.deleteCharAt(sb.length()-1);
            }

    }
}
