class Solution {
    public void solve(char[][] board) {
        
        for(int c=0; c<board[0].length; c++){
            dfs(0, c, board);
            dfs(board.length-1, c, board);
        }

        for(int r=0; r<board.length; r++){
            dfs(r, 0, board);
            dfs(r, board[0].length-1, board);
        }

        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[0].length; j++){
                if(board[i][j]=='O'){
                    board[i][j]='X';
                }
                if(board[i][j]=='T'){
                    board[i][j]='O';
                }
            }
        }
    }

    private void dfs(int r, int c , char[][]board){
        if(r<0 || c<0|| r>=board.length || c>=board[0].length || board[r][c]!='O'){
            return;
        }

        board[r][c]='T';
        dfs(r+1,c,board);
        dfs(r,c+1,board);
        dfs(r-1,c,board);
        dfs(r,c-1,board);
    }
}
