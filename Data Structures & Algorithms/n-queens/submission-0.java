class Solution {
    public List<List<String>> solveNQueens(int n) {
        
        char[][] board = new char[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                board[i][j]='.';
            }
        }

        List<List<String>> res = new ArrayList<>();
        Set<Integer> col = new HashSet<>();
        Set<Integer> pos = new HashSet<>();
        Set<Integer> neg = new HashSet<>();

        helper(0, board, n, res, col, pos, neg);
        return res;
    }

    private void helper(int row, char[][] board, int n, List<List<String>> res, Set<Integer> col, Set<Integer> pos, Set<Integer> neg) {
        if(row == n) {
            List<String> nQueen = new ArrayList<>();
            for(int i=0; i<board.length; i++){
                nQueen.add(new String(board[i]));
            }
            res.add(nQueen);
            return;
        }
        for(int i=0; i<n; i++){
            if( col.contains(i) ||
                pos.contains(row-i) ||
                neg.contains(row+i)) {
                    continue;
                }
                col.add(i);
                pos.add(row-i);
                neg.add(row+i);    
                board[row][i]='Q';    
                helper(row+1, board, n, res, col, pos, neg);
                
                col.remove(i);
                pos.remove(row-i);
                neg.remove(row+i);
                board[row][i]='.';
        }
    }
}
