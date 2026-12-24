class Solution {
    public List<List<String>> partition(String s) {

        List<List<String>> res = new ArrayList<>();

        dfs(0, s, new ArrayList<>(), res);
        
        return res;
    }

    private void dfs(int i, String s, List<String> cur, List<List<String>> res){

        if(i>=s.length()){
            res.add(new ArrayList(cur));
            return;
        }

        for(int j=i; j<s.length(); j++){
            if(isPalindrome(i,j, s)){
                cur.add(s.substring(i,j+1));
                dfs(j+1, s, cur,res);
                cur.remove(cur.size()-1);
            }
        }
    }

    private boolean isPalindrome(int i, int j, String s){
        if(i==j){
            return true;
        }
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
