class Solution {
    public void solve(char[][] board) {

        for(int col=0; col<board[0].length; col++){
            if(board[0][col]=='O'){
                bfs(0,col,board);
            }
            if(board[board.length-1][col]=='O'){
                bfs(board.length-1,col,board);
            }
        }

        for(int row=0; row<board.length; row++){
            if(board[row][0]=='O'){
                bfs(row,0,board);
            }
            if(board[row][board[0].length-1]=='O'){
                bfs(row,board[0].length-1,board);
            }
        }
        for(int i=0; i<board.length;i++){
            for(int j=0; j<board[0].length;j++){
                if(board[i][j]=='O'){
                    board[i][j]='X';
                }
                else if(board[i][j]=='T'){
                    board[i][j]='O';
                }
            }
        }
    }

    private void bfs(int row, int col, char[][]board){
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{row,col});

        while(!queue.isEmpty()){
            int length = queue.size();
            int index=0;
            while(index<length){
                int[] node = queue.poll();
                int curRow= node[0];
                int curCol= node[1];
                board[curRow][curCol]= 'T';
                int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};
                for(int[] dir : directions) {
                    int r= curRow+dir[0];
                    int c= curCol+dir[1];
                    if(r<0||c<0||r>=board.length||c>=board[0].length||board[r][c]!='O'){
                        continue;
                    }
                    queue.add(new int[]{r,c});
                }
                index++;
            }
        }

    }
}
