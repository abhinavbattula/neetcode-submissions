class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        

        int[][] memo= new int[matrix.length][matrix[0].length];
        int max=0;

        for(int i=0; i<memo.length; i++){
            Arrays.fill(memo[i], -1);
        }

        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
               dp(i,j, -1, memo, matrix); 
            }
        }

        for(int i=0; i<memo.length; i++){
            for(int j=0; j<memo[0].length; j++){
               max=Math.max(max,memo[i][j]);
            }
        }
        
        return max;
            
    }

    private int dp(int i, int j, int prev, int[][] memo, int[][]matrix){
        if(i<0 || j<0 || i>=matrix.length || j>=matrix[0].length || matrix[i][j]<=prev ){
            return 0;
        }

        if(memo[i][j]!=-1){
            return memo[i][j];
        }

        int top= 1+ dp(i+1, j, matrix[i][j], memo, matrix);
        int bottom=1+dp(i, j+1, matrix[i][j], memo, matrix); 
        int left=1+dp(i-1, j, matrix[i][j], memo, matrix); 
        int right=1+dp(i,j-1, matrix[i][j], memo,matrix);

        int maxTopBot= Math.max(top,bottom);
        int maxLeftRight= Math.max(left,right);

        memo[i][j]=Math.max(maxTopBot,maxLeftRight);

        return memo[i][j];        
    }
}
