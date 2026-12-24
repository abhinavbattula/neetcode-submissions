class Solution {
    public int numDistinct(String s, String t) {
        
        int[][] memo= new int[s.length()][t.length()];
        for(int i=0; i<s.length(); i++){
            Arrays.fill(memo[i], 0);
        }
        return dp(0, 0, s, t, memo);
    }

    private int dp(int i, int j, String s, String t, int[][] memo){

        if(j==t.length()){
            return 1;
        } 

        if(i==s.length()){
            return 0;
        }

        if(memo[i][j]>0){
            return memo[i][j];
        }

        int result = dp(i+1, j, s, t, memo);

        if(i<s.length() && j<t.length() && s.charAt(i)==t.charAt(j)){
            result+=dp(i+1, j+1, s, t,memo);
        }
        memo[i][j]=result;

        return result;
    }
}
