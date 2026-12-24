class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        Map<Integer, Set<Character>> row = new HashMap<>();
        Map<Integer, Set<Character>> col = new HashMap<>();
        Map<String, Set<Character>> block = new HashMap<>();


        for( int i=0; i<board.length; i++){
            for(int j=0; j<board[i].length; j++){

                if(board[i][j]== '.'){
                    continue;
                }
                
                String blk = (i/3) + ","+ (j/3);
                if(row.get(i) == null) {
                    row.put(i, new HashSet<Character>());
                }
                if(col.get(j) == null) {
                    col.put(j, new HashSet<Character>());
                }
                if(block.get(blk) == null) {
                    block.put(blk, new HashSet<Character>());
                }

                if(row.get(i).contains(board[i][j]) ||
                    col.get(j).contains(board[i][j]) ||
                    block.get(blk).contains(board[i][j])) {
                        return false;
                    }
                row.get(i).add(board[i][j]);
                col.get(j).add(board[i][j]);
                block.get(blk).add(board[i][j]);

            }
        }
    
    return true;
    }
}
