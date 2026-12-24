class Solution {
    public List<List<String>> partition(String s) {

        List<String> cur = new ArrayList<>();
        List<List<String>> res = new ArrayList();

        dfs(0, s, cur, res);
        return res;
    }

    private void dfs(int i, String s, List<String> cur, List<List<String>> res) {
        if(i>= s.length()) {
            res.add(new ArrayList(cur));
            return;
        }


        for(int j=i; j<s.length(); j++){
            if(isPalindrome(i,j, s)) {
                cur.add(s.substring(i,j+1));
                dfs(j+1, s, cur, res);
                cur.remove(cur.size()-1);
            }
        }
    }

    private boolean isPalindrome(int i, int j, String s) {
        if(i==j){
            return true;
        }
        String subStr = s.substring(i,j+1);

        int left=0;
        int right=subStr.length()-1;
        while(left<right){
            if(subStr.charAt(left)!=subStr.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
