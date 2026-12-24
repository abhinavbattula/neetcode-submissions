class Solution {
    public boolean exist(char[][] board, String word) {
        

        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[i].length; j++){
                StringBuilder s = new StringBuilder();
                if(dfs(i, j, s, board, word)){
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(int r, int c, StringBuilder s, char[][]board, String word) {

        if(r<0 || c<0 || r>=board.length || c>=board[0].length || s.length()>word.length() || board[r][c]=='*'){      
            return false;
        }

        s.append(board[r][c]); // this is important
        if(s.toString().equals(word)){
            return true;
        }
        
        char temp = board[r][c];
        board[r][c]='*';

        boolean down=dfs(r+1,c,s,board,word);
        boolean right=dfs(r,c+1,s,board,word);
        boolean up = dfs(r-1,c,s,board,word);
        boolean left = dfs(r,c-1,s,board,word);

        board[r][c]=temp;
        s.deleteCharAt(s.length()-1);

        return down || right || up || left;

    }


}
