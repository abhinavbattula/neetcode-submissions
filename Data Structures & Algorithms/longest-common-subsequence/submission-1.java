class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] memo= new int[text1.length()][text2.length()];
        
        for(int i=0; i<text1.length(); i++){
            Arrays.fill(memo[i], -1);
        }
        return dp(0,0,text1,text2, memo);
    }

    private int dp(int s1, int s2, String text1, String text2, int[][] memo){

        if(s1>=text1.length() || s2>=text2.length()){
            return 0;
        }
        if(memo[s1][s2]!=-1){
            return memo[s1][s2];
        }
       
        if(text1.charAt(s1) == text2.charAt(s2)){
           memo[s1][s2] = 1+dp(s1+1, s2+1, text1, text2, memo);
           return memo[s1][s2];
        }

        memo[s1][s2] = Math.max(dp(s1+1, s2, text1, text2, memo), dp(s1, s2+1, text1, text2, memo));
        return memo[s1][s2];
    }
}
