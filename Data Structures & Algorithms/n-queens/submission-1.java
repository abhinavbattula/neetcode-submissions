class Solution {
    public List<List<String>> solveNQueens(int n) {

        char[][] board = new char[n][n];

        List<List<String>> res = new ArrayList<>();

        for(int i=0; i<board.length; i++){
            Arrays.fill(board[i], '.');
        }

        Set<Integer> col = new HashSet<>();
        Set<Integer> posDiag = new HashSet<>();
        Set<Integer> negDiag = new HashSet<>();

        dfs(0, n, board, col, posDiag, negDiag, res);
        return res;
        
    }

    private void dfs(int row, int n, char[][] board, Set<Integer> col, Set<Integer> pos, Set<Integer> neg, List<List<String>> res){

          if(row==n){
            List<String> r = new ArrayList<>();
            for(int i=0; i<board.length; i++){
                StringBuilder s = new StringBuilder();
                for(int j=0; j<board[0].length; j++){
                    s.append(board[i][j]);
                }
                r.add(s.toString());
            }
            res.add(r); 
            return;
          }  

        for(int i=0; i<n; i++){
            int posDiag = row-i;
            int negDiag = row+i;
            if(!col.contains(i) && !pos.contains(posDiag) && !neg.contains(negDiag)) {
                 board[row][i]='Q';
                 col.add(i);
                 pos.add(posDiag);
                 neg.add(negDiag);
                 dfs(row+1, n, board, col, pos, neg,res);
                 col.remove(i);
                 pos.remove(posDiag);
                 neg.remove(negDiag);
                 board[row][i]='.';
            }
        }    
    }
}
