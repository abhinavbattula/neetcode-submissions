class Solution {
    public int minDistance(String word1, String word2) {
        
        return dp(0,0,word1,word2);
    }

    private int dp(int i, int j, String word1, String word2){
        if(i==word1.length() && j == word2.length()){
            return 0;
        }
        if(i==word1.length()){
            return word2.length()-j;
        }
        if(j==word2.length()){
            return word1.length()-i;
        }

        if(word1.charAt(i)==word2.charAt(j)){
            return dp(i+1, j+1, word1, word2);
        }

        //else do minimum of insert, delete, and replace

        int res=Math.min(1+dp(i+1, j, word1, word2), 1+dp(i, j+1, word1, word2)); //insert && delete
        res=Math.min(res, 1+dp(i+1, j+1, word1, word2)); //replace 

        return res;     
    }
}
