class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer,Set<Character>> row = new HashMap<>();
        Map<Integer, Set<Character>> col = new HashMap<>();
        Map<String, Set<Character>> block = new HashMap<>();

        for(int i=0; i<board.length; i++){
            for(int j=0; j<board.length; j++){
                if(board[i][j]=='.'){
                    continue;
                }
                if(row.get(i)==null){
                    row.put(i, new HashSet<>());
                }
                if(col.get(j)==null){
                    col.put(j, new HashSet<>());
                }
                if(block.get(i/3+""+j/3)==null){
                    block.put(i/3+""+j/3, new HashSet<>());
                }

                if(row.get(i).contains(board[i][j]) ||
                    col.get(j).contains(board[i][j]) ||
                    block.get(i/3+""+j/3).contains(board[i][j])){
                        return false;
                    }
                row.get(i).add(board[i][j]);
                col.get(j).add(board[i][j]);
                block.get(i/3+""+j/3).add(board[i][j]);    
            }
        }

        return true;
    }
}
